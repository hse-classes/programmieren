// Exportiert von jedem Block (slides/blockN) die Folien und das Cheat-Sheet als PDF nach pdf/.
// Aufruf im Repo-Root:  node slides/tools/export-pdf.mjs [ausgabeordner]
// Braucht Playwright (npm install playwright && npx playwright install chromium).
import { existsSync } from 'node:fs';
import { createServer } from 'node:http';
import { readFile, readdir, mkdir, stat } from 'node:fs/promises';
import { extname, join, normalize, resolve } from 'node:path';
import { chromium } from 'playwright';

const root = resolve('.');
const outDir = resolve(process.argv[2] ?? 'pdf');
const types = {
  '.html': 'text/html', '.md': 'text/markdown', '.js': 'text/javascript', '.mjs': 'text/javascript',
  '.css': 'text/css', '.png': 'image/png', '.jpg': 'image/jpeg', '.jpeg': 'image/jpeg', '.gif': 'image/gif',
  '.svg': 'image/svg+xml', '.woff': 'font/woff', '.woff2': 'font/woff2', '.ttf': 'font/ttf', '.java': 'text/plain',
};

// Kleiner Webserver für das ganze Repo, damit code-include.js die Dateien aus src/ findet
const server = createServer(async (req, res) => {
  const path = normalize(decodeURIComponent(new URL(req.url, 'http://x').pathname));
  let file = join(root, path);
  if (!file.startsWith(root)) { res.writeHead(403).end(); return; }
  try {
    if ((await stat(file)).isDirectory()) file = join(file, 'index.html');
    const body = await readFile(file);
    res.writeHead(200, { 'Content-Type': (types[extname(file).toLowerCase()] ?? 'application/octet-stream') + '; charset=utf-8' });
    res.end(body);
  } catch {
    res.writeHead(404).end();
  }
});
await new Promise((r) => server.listen(0, '127.0.0.1', r));
const base = `http://127.0.0.1:${server.address().port}`;

const blocks = (await readdir(join(root, 'slides'), { withFileTypes: true }))
  .filter((d) => d.isDirectory() && /^block\d+$/.test(d.name))
  .map((d) => d.name)
  .sort((a, b) => parseInt(a.slice(5), 10) - parseInt(b.slice(5), 10));

await mkdir(outDir, { recursive: true });
const browser = await chromium.launch();
let failed = false;

// Code-Beispiele, die code-include.js nicht laden konnte, brechen den Lauf am Ende ab
const checkCode = async (page, name) => {
  const missing = await page.$$eval('code[data-src]', (els) =>
    els.filter((e) => e.textContent.startsWith('// Code konnte nicht geladen werden')).map((e) => e.dataset.src));
  if (missing.length) { failed = true; console.error(`${name}: Code fehlt: ${missing.join(', ')}`); }
};

// Dateiname aus dem <title>, z. B. "Block-2-Einfuehrung-in-Java.pdf" (ohne Umlaute/Sonderzeichen für Moodle)
const pdfFile = async (page) => {
  const title = (await page.title()).split(' – ')[0]
    .replace(/ä/g, 'ae').replace(/ö/g, 'oe').replace(/ü/g, 'ue').replace(/Ä/g, 'Ae').replace(/Ö/g, 'Oe')
    .replace(/Ü/g, 'Ue').replace(/ß/g, 'ss').replace(/[^A-Za-z0-9]+/g, '-').replace(/^-|-$/g, '');
  return join(outDir, `${title}.pdf`);
};

for (const block of blocks) {
  const page = await browser.newPage({ viewport: { width: 1280, height: 720 } });
  const errors = [];
  page.on('console', (m) => { if (m.type() === 'error') errors.push(m.text()); });
  page.on('pageerror', (e) => errors.push(e.message));

  await page.goto(`${base}/slides/${block}/index.html?print-pdf`, { waitUntil: 'networkidle' });
  // Warten, bis reveal.js fertig ist (inkl. nachgeladenem Code) und das PDF-Layout steht
  // (init.js setzt die Klasse hse-pdf-ready, wenn Logo und Fußzeile auf allen Seiten stehen)
  await page.waitForFunction(() => window.Reveal?.isReady()
    && document.documentElement.classList.contains('hse-pdf-ready'), null, { timeout: 60000 });
  await page.evaluate(async () => {
    await document.fonts.ready;
    await Promise.all([...document.images].filter((i) => !i.complete)
      .map((i) => new Promise((r) => { i.onload = i.onerror = r; })));
  });
  await page.waitForTimeout(500);

  await checkCode(page, block);
  const file = await pdfFile(page);
  await page.pdf({ path: file, preferCSSPageSize: true, printBackground: true });

  // Folien, die nicht auf eine Seite passen, landen auf mehreren PDF-Seiten: Hinweis ausgeben
  const tooLong = await page.$$eval('.pdf-page', (pages) => pages.flatMap((p, i) => {
    const h = parseFloat(p.style.height);
    const one = parseFloat(pages.map((x) => parseFloat(x.style.height)).sort((a, b) => a - b)[0]);
    return h > one * 1.5 ? [`Folie ${i + 1} (${p.querySelector('h2,h1')?.textContent.trim() ?? 'ohne Titel'})`] : [];
  }));
  const slides = await page.$$eval('.pdf-page', (p) => p.length);
  console.log(`${block}: ${slides} Folien -> ${file}`);
  if (tooLong.length) console.warn(`${block}: zu lang, im PDF auf mehrere Seiten verteilt: ${tooLong.join('; ')}`);
  if (errors.length) console.warn(`${block}: Browser-Fehler:\n  ${errors.join('\n  ')}`);
  await page.close();
}

// Cheat-Sheets: je Block eine A4-Seite aus cheatsheet.html
for (const block of blocks) {
  if (!existsSync(join(root, 'slides', block, 'cheatsheet.html'))) continue;
  const name = `${block}/cheatsheet`;
  const page = await browser.newPage();
  page.on('pageerror', (e) => console.error(`${name}: Browser-Fehler: ${e.message}`));
  await page.emulateMedia({ media: 'print' });
  await page.goto(`${base}/slides/${name}.html`, { waitUntil: 'networkidle' });
  await page.waitForSelector('html.cheatsheet-ready', { state: 'attached', timeout: 60000 });
  await page.evaluate(() => document.fonts.ready);
  await checkCode(page, name);

  // Was nicht in die drei Spalten passt, wäre im PDF abgeschnitten
  const tooLong = await page.$eval('main', (m) => m.scrollWidth > m.clientWidth + 1 || m.scrollHeight > m.clientHeight + 1);
  if (tooLong) { failed = true; console.error(`${name}: zu lang für eine A4-Seite, bitte cheatsheet.md kürzen`); }

  const file = await pdfFile(page);
  await page.pdf({ path: file, preferCSSPageSize: true, printBackground: true });
  console.log(`${name}: -> ${file}`);
  await page.close();
}

await browser.close();
server.close();
if (failed) process.exit(1);
