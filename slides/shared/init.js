// Gemeinsame reveal.js-Konfiguration für alle Blöcke
Reveal.initialize({
  hash: true,
  slideNumber: 'c/t',
  width: 1280,
  height: 720,
  margin: 0.04,
  center: false,
  transition: 'none',
  plugins: [RevealMarkdown, RevealCodeInclude, RevealHighlight, RevealNotes, RevealSearch, RevealZoom],
}).then(() => {
  // Lange Code-Beispiele automatisch kleiner setzen, damit sie auf die Folie passen
  document.querySelectorAll('.reveal pre code').forEach((code) => {
    const lines = code.textContent.split('\n').length;
    const pre = code.closest('pre');
    if (lines > 24) pre.style.fontSize = '0.42em';
    else if (lines > 16) pre.style.fontSize = '0.5em';
  });
});

// PDF-Export (?print-pdf): Logo und Fußzeile auf jede Seite kopieren,
// sonst stehen sie nur auf der ersten Seite
Reveal.on('pdf-ready', () => {
  const extras = document.querySelectorAll('body > .hse-logo, body > .hse-footer');
  document.querySelectorAll('.reveal .pdf-page').forEach((page) => {
    extras.forEach((el) => page.appendChild(el.cloneNode(true)));
  });
  extras.forEach((el) => el.remove());
  document.documentElement.classList.add('hse-pdf-ready');
});
