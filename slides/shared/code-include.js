/*
 * Bindet Code aus echten Dateien in die Folien ein.
 *
 *   <pre><code class="language-java"
 *              data-src="../../src/hse/programmieren/block2/Beispiel.java"
 *              data-region="beispiel1"></code></pre>
 *
 * data-src     Pfad zur Datei (relativ zur index.html des Blocks)
 * data-region  zeigt nur den Teil zwischen "// region NAME" und "// endregion"
 *              (die Marker faltet IntelliJ auch als Region zusammen)
 * data-lines   alternativ Zeilenbereiche, z. B. "3-7" oder "1,4-6"
 *
 * Gemeinsame Einrückung wird entfernt. data-line-numbers funktioniert wie gewohnt.
 * Das Plugin muss in init.js vor RevealHighlight stehen.
 */
const RevealCodeInclude = {
  id: 'code-include',
  init: (deck) => {
    const cache = {};
    const load = (src) => (cache[src] ??= fetch(src).then((r) => {
      if (!r.ok) throw new Error(`${r.status} ${r.statusText}`);
      return r.text();
    }));

    const pickRegion = (lines, name) => {
      const start = lines.findIndex((l) => l.trim() === `// region ${name}`);
      if (start < 0) throw new Error(`Region "${name}" nicht gefunden`);
      let depth = 0;
      for (let i = start + 1; i < lines.length; i++) {
        const t = lines[i].trim();
        if (t.startsWith('// region ')) depth++;
        else if (t === '// endregion') {
          if (depth === 0) return lines.slice(start + 1, i);
          depth--;
        }
      }
      throw new Error(`Region "${name}" ohne "// endregion"`);
    };

    const pickLines = (lines, spec) => spec.split(',').flatMap((part) => {
      const [a, b] = part.split('-').map((n) => parseInt(n, 10));
      return lines.slice(a - 1, isNaN(b) ? a : b);
    });

    const dedent = (lines) => {
      while (lines.length && !lines[0].trim()) lines.shift();
      while (lines.length && !lines[lines.length - 1].trim()) lines.pop();
      const indent = Math.min(...lines.filter((l) => l.trim()).map((l) => l.match(/^\s*/)[0].length));
      return lines.map((l) => l.slice(Math.min(indent, l.match(/^\s*/)[0].length)));
    };

    const blocks = deck.getRevealElement().querySelectorAll('code[data-src]');
    return Promise.all([...blocks].map(async (code) => {
      const src = code.getAttribute('data-src');
      try {
        let lines = (await load(src)).replace(/\r\n/g, '\n').split('\n');
        if (code.hasAttribute('data-region')) lines = pickRegion(lines, code.getAttribute('data-region'));
        else if (code.hasAttribute('data-lines')) lines = pickLines(lines, code.getAttribute('data-lines'));
        // verschachtelte Region-Marker nicht anzeigen
        lines = lines.filter((l) => !/^\s*\/\/ (region .*|endregion)\s*$/.test(l));
        code.textContent = dedent(lines).join('\n');
      } catch (e) {
        code.textContent = `// Code konnte nicht geladen werden: ${src}\n// ${e.message}`;
        console.error('code-include:', src, e);
      }
    }));
  },
};
