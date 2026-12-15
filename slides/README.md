# Vorlesungsfolien (reveal.js)

Die Folien zu *Programmieren 1 WKB* liegen hier als Code: pro Block ein Ordner mit einer Markdown-Datei.

```
slides/
├── index.html            Übersicht über alle Blöcke
├── shared/               gemeinsam genutzt
│   ├── reveal/           reveal.js 6.0.2 (lokal, funktioniert offline)
│   ├── hse.css           HSE-Theme (Farben, Logo, Fußzeile)
│   └── init.js           reveal.js-Konfiguration
└── blockN/
    ├── index.html        Einstieg (muss man normalerweise nicht anfassen)
    ├── slides.md         ← hier stehen die Folien
    └── img/              Bilder des Blocks
```

## Ansehen

Die Folien laden `slides.md` per HTTP, deshalb braucht es einen kleinen lokalen Webserver
(Doppelklick auf die HTML-Datei reicht nicht):

- **IntelliJ:** `slides/index.html` öffnen und oben rechts auf das Browser-Symbol klicken.
- **Terminal:** im Ordner `slides` z. B. `npx serve` oder `python -m http.server` starten
  und `http://localhost:3000` bzw. `:8000` öffnen.

Tastenkürzel in der Präsentation: `S` Sprecheransicht mit Notizen, `F` Vollbild,
`Esc` Folienübersicht, `Strg+Shift+F` Suche, `?` alle Kürzel.
PDF-Export: URL mit `?print-pdf` öffnen und im Browser drucken.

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

## Herkunft

Alle Blöcke wurden automatisch aus `Programmieren-1-WKB.pptx` konvertiert.
Jede Folie hat einen Kommentar `<!-- Folie N -->` und in den Notizen „Original: PPTX-Folie N“,
damit man sie mit der alten Präsentation abgleichen kann.

- Code-Screenshots wurden per Texterkennung in echte Code-Blöcke mit Syntax-Highlighting umgewandelt und
  durchgesehen. Einzelne Tippfehler aus der Erkennung sind trotzdem möglich.
- Diagramme aus PowerPoint-Formen (Kästen, Pfeile) sind als Bild `img/folieNNN-diagramm.png` übernommen.
- Fotos, Memes, QR-Codes und Screenshots von IntelliJ/Javadoc bleiben Bilder.
