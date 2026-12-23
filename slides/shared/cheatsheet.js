// Baut aus cheatsheet.md eine A4-Seite. Nutzt Markdown, Code-Include und
// Syntax-Highlighting der Folien, damit beides gleich funktioniert.
(async () => {
  const main = document.querySelector('main');

  // Die Plugins erwarten eine reveal.js-Präsentation, für ein Blatt reichen diese zwei Funktionen
  const deck = { getConfig: () => ({}), getRevealElement: () => main };
  const markdown = RevealMarkdown();
  markdown.init(deck);

  const response = await fetch('cheatsheet.md');
  if (!response.ok) throw new Error(`cheatsheet.md: ${response.status}`);
  const html = markdown.marked.parse(await response.text());

  // Jede Überschrift "## …" beginnt einen Kasten, der nicht über Spalten umbricht
  const source = document.createElement('div');
  source.innerHTML = html;
  let section = null;
  for (const node of [...source.children]) {
    if (node.tagName === 'H2' || !section) {
      section = main.appendChild(document.createElement('section'));
    }
    section.appendChild(node);
  }

  await RevealCodeInclude.init(deck);
  main.querySelectorAll('pre code').forEach((code) => RevealHighlight().hljs.highlightElement(code));

  // Größte Schrift suchen, die noch auf die Seite passt. Code wächst nicht mit, sonst brechen Zeilen um.
  await document.fonts.ready;
  const fits = () => main.scrollWidth <= main.clientWidth + 1 && main.scrollHeight <= main.clientHeight + 1;
  for (let scale = 1.25; scale >= 0.95; scale -= 0.01) {
    document.documentElement.style.setProperty('--text', scale);
    document.documentElement.style.setProperty('--code', Math.min(scale, 1));
    if (fits()) break;
  }

  // Signal für slides/tools/export-pdf.mjs
  document.documentElement.classList.add('cheatsheet-ready');
})();
