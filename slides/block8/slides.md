<!-- .slide: class="block-title" -->

# Block 8

### Mengenoperationen und Files

Note:


---

<!-- Folie 152 -->

## Mengenoperationen und FILES: <span>Operationen und Sortierung</span>

- <strong>List</strong>

<img src="img/44d1206e2b.png" alt="">

<img src="img/67dfe707c7.png" alt="">

<img src="img/123be34720.png" alt="">

Note:

---

<!-- Folie 153 -->

## Mengenoperationen und FILES: <span>Operationen und Sortierung</span>

- <strong>List</strong>

<img src="img/80209f8a98.png" alt="">

Note:

---

<!-- Folie 154 -->

## Mengenoperationen und FILES: <span>Operationen und Sortierung</span>

- <strong>List</strong>
    - <strong>Übung</strong>
      - Erstelle eine Klasse Auto, welche eine Menge von Radiosendernnamen hat
      - Gib den Sender auf der Konsole aus, ob es grundsätzlich den Sender BIG FM gibt
      - Falls es den Sender gibt, gib die Position des Senders aus
      - Verwende dafür <strong>keinen</strong> Loop (egal ob for, while oder recursion)

Note:

---

<!-- Folie 155 -->

## Mengenoperationen und FILES: <span>Operationen und Sortierung</span>

- <strong>Referenzdatentypen in Referenzdatentypen</strong>
    - Ein Auto hat Radiosender, nicht nur Namen, sondern mehr als das
      - Radiosendername (BigFM)
      - Logo/Symbol
      - Frequenz (89.5 MHz/UKW)

<img src="img/eb23d0a6e2.png" alt="">

Note:

---

<!-- Folie 156 -->

## Mengenoperationen und FILES: <span>Operationen und Sortierung</span>

- <strong>Referenzdatentypen in Referenzdatentypen</strong>
    - <strong>Übung</strong>
      - Erstelle eine Klasse Auto, welche eine Menge von Radiosendern hat
      - Gib den Sender auf der Konsole aus, ob es grundsätzlich den Sender BIG FM gibt
      - Falls es den Sender gibt, gib die Frequenz des Senders aus
      - Verwende dafür <strong>keinen</strong> Loop (egal ob for, while oder recursion)
      - Vorsicht bei der Verwendung von der <strong>equals()</strong> und <strong>contains()</strong> Methode (<strong>Tipp</strong>: Referenz vs. Wert)

Note:

---

<!-- Folie 157 -->

## Mengenoperationen und FILES: <span>Operationen und Sortierung</span>

<div class="cols">
<div>

- <strong>Aus Dateien lesen und in Dateien schreiben</strong>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block8/folien/folie157/Beispiele.java" data-region="beispiel1"></code></pre>

</div>
<div>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block8/examples/ReadWrite.java" data-region="folie157"></code></pre>

</div>
</div>

Note:

---

<!-- Folie 158 -->

## Mengenoperationen und FILES: <span>Operationen und Sortierung</span>

- <strong>Aus Dateien lesen und in Dateien schreiben</strong>
    - <strong>Übung</strong>
      - Erstelle eine Klasse Datei, welche eine zufällige Menge von Radiosendernamen hat
      - Lese alle Sendernamen ein und speichere die Menge
      - Sortiere diese Menge alphabetisch
      - Gib die sortierte Menge auf der Konsole aus

Note:

---

## Quellen: <span>Offizielle Java-Dokumentation</span>

<p class="subtitle">Zum Nachschlagen (Java 25)</p>

<div class="cols">
<div>

<strong>API-Doku zu diesem Block</strong>

- [List](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/List.html): contains(), indexOf(), sort()
- [Collections](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Collections.html): sort(), reverse()
- [Comparable](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Comparable.html): natürliche Reihenfolge
- [Comparator](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Comparator.html): eigene Reihenfolge
- [Objects](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Objects.html): equals() und hash()
- [File](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/io/File.html): Pfad zu einer Datei
- [FileWriter](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/io/FileWriter.html): Text in Dateien schreiben
- [Scanner](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Scanner.html): Dateien zeilenweise lesen

</div>
<div>

<strong>Sprache und Einstieg</strong>

- [Paket java.util](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/package-summary.html)
- [Paket java.io](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/io/package-summary.html)
- [Startseite der Java-25-API](https://docs.oracle.com/en/java/javase/25/docs/api/index.html)
- [Alle Klassen und Interfaces](https://docs.oracle.com/en/java/javase/25/docs/api/allclasses-index.html)

</div>
</div>

Note:
