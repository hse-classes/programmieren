# Vorlesungsfolien (reveal.js)

Die Folien zu *Programmieren 1 WKB* liegen hier als Code: pro Block ein Ordner mit einer Markdown-Datei.

```
slides/
├── index.html            Übersicht über alle Blöcke
├── shared/               gemeinsam genutzt
│   ├── reveal/           reveal.js 6.0.2 (lokal, funktioniert offline)
│   ├── hse.css           HSE-Theme (Farben, Logo, Fußzeile)
│   ├── code-include.js   bindet Code aus src/ in die Folien ein
│   ├── init.js           reveal.js-Konfiguration
│   └── cheatsheet.css/.js  Layout der Cheat-Sheets
├── tools/                PDF-Export (wird von der GitHub Action genutzt)
└── blockN/
    ├── index.html        Einstieg (muss man normalerweise nicht anfassen)
    ├── slides.md         ← hier stehen die Folien
    ├── cheatsheet.html   Einstieg Cheat-Sheet (muss man normalerweise nicht anfassen)
    ├── cheatsheet.md     ← hier steht das Cheat-Sheet
    └── img/              Bilder des Blocks
```

## Ansehen

Die Folien laden `slides.md` und die Java-Dateien aus `src/` per HTTP. Deshalb braucht es einen
kleinen lokalen Webserver, der das **ganze Repo** ausliefert (Doppelklick auf die HTML-Datei reicht nicht):

- **IntelliJ:** `slides/index.html` öffnen und oben rechts auf das Browser-Symbol klicken.
- **Terminal:** im **Repo-Root** z. B. `npx serve` oder `python -m http.server` starten
  und `http://localhost:3000/slides/` bzw. `http://localhost:8000/slides/` öffnen.
  Ein Server, der nur im Ordner `slides` läuft, findet den Code aus `src/` nicht.

Tastenkürzel in der Präsentation: `S` Sprecheransicht mit Notizen, `F` Vollbild,
`Esc` Folienübersicht, `Strg+Shift+F` Suche, `?` alle Kürzel.
PDF-Export von Hand: URL mit `?print-pdf` öffnen und im Browser drucken (Ziel „Als PDF speichern“, Ränder „Keine“).

## PDFs für Moodle (automatisch)

Bei jedem Push auf `main` baut GitHub automatisch aus jedem Block ein PDF mit den Folien und eines mit dem Cheat-Sheet. Man muss dafür nichts tun.

1. Auf der Repo-Seite rechts unter **Releases** den obersten Eintrag „Folien …“ öffnen
   (oder direkt `https://github.com/hse-classes/programmieren/releases/latest`).
2. Unter **Assets** liegen die PDFs, z. B. `Block-4-Schleifen-Collections-und-Klassen.pdf`
   und `Block-4-Cheat-Sheet-Schleifen-Collections-und-Klassen.pdf`.
   Herunterladen und in Moodle hochladen.

- Es bleiben nur die **letzten 5 Releases**, ältere werden samt PDFs automatisch gelöscht.
- Ob der Lauf geklappt hat, steht unter dem Reiter **Actions** („Folien als PDF“, grüner Haken).
  Dort kann man ihn über **Run workflow** auch von Hand starten.
- Der Lauf bricht ab (roter Haken, kein neues Release), wenn ein `data-src`-Code nicht geladen werden kann
  oder ein Cheat-Sheet nicht auf eine Seite passt. Im Log steht dann, woran es liegt.
- Folien, die zu lang für eine Seite sind, landen im PDF auf zwei Seiten. Das Log zeigt sie als Hinweis
  „zu lang“ an. Dann am besten die Folie kürzen oder aufteilen.

Die Einstellungen stehen in `.github/workflows/folien-pdf.yml`, das Export-Skript in `slides/tools/export-pdf.mjs`.
Lokal ausprobieren (Node.js nötig): `cd slides/tools && npm install && npx playwright install chromium && npm run pdf`,
die PDFs landen dann im Ordner `pdf/` im Repo-Root.

## Folien bearbeiten

In `slides.md` trennt eine Zeile mit `---` die Folien. Alles nach `Note:` sind Sprechernotizen.

````markdown
## Kapitel: <span>Unterthema</span>
<p class="subtitle">Untertitel</p>

- Stichpunkt
  - Unterpunkt

```java
int speed = 50;
```

Note:
Sprechernotiz
````

### Code aus echten Java-Klassen

Code-Beispiele stehen nicht in der Folie, sondern in kompilierbaren Klassen unter `src/`.
Die Folie verweist nur darauf:

```html
<pre><code class="language-java"
  data-src="../../src/hse/programmieren/block4/Car.java"
  data-region="folie085"></code></pre>
```

- `data-src`: Pfad zur Datei, relativ zum Block-Ordner.
- `data-region`: zeigt nur den Teil zwischen `// region NAME` und `// endregion`. IntelliJ kennt diese
  Kommentare und kann die Bereiche falten, man kann die Klasse also frei weiterbearbeiten.
- `data-lines="3-7"`: alternativ feste Zeilen (bricht, wenn sich die Datei ändert, daher lieber Regionen).
- `data-line-numbers="2"` hebt wie bei reveal.js üblich einzelne Zeilen hervor.

Die gemeinsame Einrückung wird automatisch entfernt. Beispiele aus den alten Folien liegen in
`src/hse/programmieren/blockN/folien/folieNNN/` (NNN = Foliennummer der alten PPTX). Einzelne Anweisungen
stehen dort als Methoden `beispiel1()`, `beispiel2()` … in `Beispiele.java`, jede Datei hat eine `main`.
Wo es schon eine passende Klasse im Repo gab, verweist die Folie direkt darauf.

Inline geblieben sind nur Code-Stücke, die keine sinnvolle Klasse ergeben: Lückentexte mit `#`,
Syntax-Schemata wie `if (Bedingung)`, einzelne Ausdrücke wie `text.length()`, absichtlich falscher Code
für Debugging-Übungen und Konsolenausgaben.

Zwei Spalten:

````markdown
<div class="cols">
<div>

- Text links

</div>
<div>

```java
// Code rechts
```

</div>
</div>
````

## Cheat-Sheets bearbeiten

Jeder Block hat ein Cheat-Sheet auf **einer A4-Seite** (`blockN/cheatsheet.html`, verlinkt in der Übersicht).
Der Inhalt steht in `cheatsheet.md`:

- `## Titel` beginnt einen neuen Kasten. Die Kästen verteilen sich von selbst auf drei Spalten.
- `> Text` ergibt einen rot markierten Merkkasten.
- Code wird wie in den Folien per `data-src` und `data-region` eingebunden. Die Klassen liegen in
  `src/hse/programmieren/blockN/cheatsheet/`. Zeilen bis etwa 56 Zeichen passen ohne Umbruch.
- Die Schriftgröße passt sich an den Inhalt an. Wird es trotzdem zu viel, bricht der PDF-Lauf mit
  „zu lang für eine A4-Seite“ ab, dann `cheatsheet.md` kürzen.

## Herkunft

Alle Blöcke wurden automatisch aus `Programmieren-1-WKB.pptx` konvertiert.
Jede Folie hat einen Kommentar `<!-- Folie N -->` mit der Nummer der alten PPTX-Folie.

- Code-Screenshots wurden per Texterkennung in echte Code-Blöcke mit Syntax-Highlighting umgewandelt und
  durchgesehen. Einzelne Tippfehler aus der Erkennung sind trotzdem möglich.
- Diagramme aus PowerPoint-Formen (Kästen, Pfeile) sind als Bild `img/folieNNN-diagramm.png` übernommen.
- Fotos, Memes, QR-Codes und Screenshots von IntelliJ/Javadoc bleiben Bilder.
