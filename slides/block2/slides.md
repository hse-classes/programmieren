<!-- .slide: class="block-title" -->

# Block 2

### Einführung in Java

Note:


---

<!-- Folie 10 -->

## Einführung in JAVA

<p class="subtitle">Was ist eine Funktion?</p>

<img class="diagram" src="img/folie010-diagramm.png" alt="Diagramm Folie 10">

Note:

---

<!-- Folie 11 -->

## Einführung in JAVA

<p class="subtitle">Was ist ein Programm?</p>

<img class="diagram" src="img/folie011-diagramm.png" alt="Diagramm Folie 11">

Note:

---

<!-- Folie 12 -->

## Einführung in JAVA

<p class="subtitle">Onboarding</p>

<div class="cols">
<div>

- <strong>Was brauchen wir zum Programmieren?</strong>
  - <strong>Einen Computer</strong> (die Hardware)
  - <strong>Einen Editor</strong> (zum Code schreiben)
  - <strong>Software Development Kit</strong> (damit der Computer die Sprache versteht)
- <strong>Was brauchen wir zum Java Programmieren?</strong>
  - <strong>Windows, MacOS, Linux</strong> (einfach egal, läuft überall)
  - <strong>IntelliJ</strong> (oder eine andere Entiwcklungsumgebung)
  - <strong>Java Development Kit</strong> (JDK)
  - Downloads
    - [Download JDK 27](https://jdk.java.net/27/)
    - [Download Git](https://git-scm.com/downloads)
    - <strong>[Download IntelliJ IDEA](https://www.jetbrains.com/idea/download)</strong>

- <strong>Intellij</strong> hat <strong>Java</strong> und <strong>Git</strong> integriert

</div>
<div>

- <strong>Für die heutige Vorlesungnoch nicht wichtig</strong>

</div>
</div>

Note:

---

<!-- Folie 13 -->

## Einführung in JAVA

<p class="subtitle">Legen wir jetzt los?</p>

<div class="cols">
<div>

- <strong>Was wir vorher noch Wissen müssen</strong>
  - Der Java Compiler wandelt unseren Text-Code in Bytecode um - eine Zwischensprache, die die JVM versteht. Die JVM wandelt dann diesen Bytecode zur Laufzeit in Maschinencode um.
- <strong>Was ist JVM?</strong>
  - Java Virtual Maschine, die Laufzeitumgebung für Java und andere Sprachen.
- <strong>Was ist Bytecode?</strong>
  - Programmcode, welcher von der JVM gelesen werden kann.
- <strong>Was ist Maschinencode?</strong>
  - Einsen und Nullen (01010111)

</div>
<div>

<img class="diagram" src="img/folie013-diagramm.png" alt="Diagramm Folie 13">

</div>
</div>

Note:

---

<!-- Folie 14 -->

## Einführung in JAVA

<p class="subtitle">Wie sieht das konkret aus?</p>

<div class="cols">
<div>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block2/folien/folie014/VehicleApplication.java" data-region="folie"></code></pre>

<img src="img/83debd04fe.png" alt="">

</div>
<div>

<img src="img/e31de0c28a.png" alt="">

</div>
</div>

Note:

---

<!-- Folie 15 -->

## Einführung in JAVA

<p class="subtitle">Programmstruktur</p>

<img class="diagram" src="img/folie015-diagramm.png" alt="Diagramm Folie 15">

Note:

---

<!-- Folie 16 -->

## Einführung in JAVA

<p class="subtitle">Leere Klasse</p>

<div class="cols">
<div>

- <strong>package</strong> beschreibt den Ort der Datei/Klasse
- <strong>public</strong> beschreibt die Sichtbarkeit einer Datei/Klasse
- <strong>class</strong> definiert den Typ der Datei/Klasse
- <strong>VehicleApplication</strong> definiert den Namen der Datei/Klasse

</div>
<div>

<img class="diagram" src="img/folie016-diagramm.png" alt="Diagramm Folie 16">

<pre><code class="language-java" data-src="../../src/hse/programmieren/block2/folien/folie016/VehicleApplication.java" data-region="folie"></code></pre>

</div>
</div>

Note:

---

<!-- Folie 17 -->

## Einführung in JAVA

<p class="subtitle">Minimales Programm</p>

<img class="diagram" src="img/folie017-diagramm.png" alt="Diagramm Folie 17">

Note:

---

<!-- Folie 18 -->

## Einführung in JAVA

<p class="subtitle">Vereinfachte Begriffserklärung</p>

<div class="cols">
<div>

- <strong>package</strong> beschreibt den Ort der Klasse
- <strong>public</strong> beschreibt die Sichtbarkeit einer Methode
- <strong>class</strong> definiert den Typ der Datei
- <strong>static</strong> beschreibt ob eine Variable oder Methode einer Klasse oder einem Objekt gehört
- <strong>void</strong> definiert den Rückgabetyp der Methode
- <strong>main</strong> definiert den Namen der Methode über den siespäter referenziert wird
- <strong>args</strong> definiert den Namen der Variable die an die Methode übergeben wird
- <strong>.</strong> Zugriff auf eine Variable oder Methode der Klasse
- <strong>String</strong> Typ der Variable
- <strong>\[\]</strong> Liste von Werten des angegebenen Typs
- <strong>;</strong> beendet einen Programmausdruck
- <strong>{}</strong> definiert einen Code-Bereich/Block
- <strong>()</strong> Eingaben für Methoden

</div>
<div>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block2/folien/folie014/VehicleApplication.java" data-region="folie"></code></pre>

</div>
</div>

Note:

---

<!-- Folie 19 -->

## Einführung in JAVA

<p class="subtitle">Variablen</p>

<div class="cols">
<div>

- <strong>Variablen</strong> haben einen Namen und können einen Wert speichern.

<img src="img/b09e88447b.png" alt="">

<img class="diagram" src="img/folie019-diagramm.png" alt="Diagramm Folie 19">

</div>
<div>

<img src="img/02bf539dd4.png" alt="">

</div>
</div>

Note:

---

<!-- Folie 20 -->

## Einführung in JAVA

<p class="subtitle">Was gibt es für Variablentypen?</p>

| Typname | Wertebereich | Beispielwert | Standartwert | Größe | Primitiv |
|---|---|---|---|---|---|
| boolean | true/false | true | false | 1 bit | ja |
| char | 0 / 65535 UFT-16 | 'c' | 0 | 16 bit | ja |
| byte | -128 / 127 | 32 | 0 | 8 bit | ja |
| short | -32768 / 32767 | 32000 | 0 | 16 bit | ja |
| int | -2147483648 / 21474483647 | 49190123456 | 0 | 32 bit | ja |
| long | -9223372036854775808 / 9223372036854775807 | 1L | 0L | 64 bit | ja |
| float | 1.4e-045 - 3.4e+038 | 3.14159265358979323F | 0F | 32 bit | ja |
| double | 4.9e-324 - 1.7e+308 | 3D | 0D | 64 bit | ja |
| String | null, leer bis 21474483645 Zeichen | "Das Auto" | null | 319 Gbit | nein |


Note:

---

<!-- Folie 21 -->

## Einführung in JAVA

<p class="subtitle">Variablen definieren</p>

<div class="cols">
<div>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block2/folien/folie021/Beispiele.java" data-region="beispiel1"></code></pre>

</div>
<div>

```text
WDB00000000000001
P
7
250
2000000
315532800000
90.14
50.937531
true
```

</div>
</div>

Note:

---

<!-- Folie 22 -->

## Einführung in JAVA

<p class="subtitle">Variablen benutzen</p>

<div class="cols">
<div>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block2/folien/folie022/VehicleApplication.java" data-region="folie"></code></pre>

</div>
<div>

```text
Fuel after: 52.98
```

</div>
</div>

Note:

---

<!-- Folie 23 -->

## Einführung in JAVA

<p class="subtitle">Ausgabe von Daten</p>

<img class="diagram" src="img/folie023-diagramm.png" alt="Diagramm Folie 23">

<img src="img/4119f6327e.png" alt="">

Note:

---

<!-- Folie 24 -->

## Einführung in JAVA

<p class="subtitle">Eingabe von Daten</p>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block2/folien/folie024/VehicleApplication.java" data-region="folie"></code></pre>

- Beispiel mit Eingabe

Note:

---

<!-- Folie 25 -->

## Einführung in JAVA

<p class="subtitle">Begriffserklärung</p>

<div class="cols">
<div>

- <strong>import</strong> So werden Klassen in den aktuellen Bereich geladen
- <strong>new</strong> Ein neues Objekt wird erstellt, was kein primitiver Datentyp ist
- <strong>scanner.nextFloat()</strong> Liest die nächste Eingabe in der Konsole aus
- <strong>System.out.println()</strong> Gibt die übergebenen Daten auf der Konsole aus
- <strong>Wichtig!</strong>
  - Warum haben wir <strong>import</strong> davor nicht benötigt? Wir nutzen ja schon <strong>String</strong> und <strong>System</strong>!
    - Der Java-Compier importiert automatisch 3 Pakete
      - Das <strong>default</strong> package
      - Das <strong>java.lang</strong> package
      - Das <strong>aktuelle</strong> package

</div>
<div>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block2/folien/folie024/VehicleApplication.java" data-region="folie"></code></pre>

</div>
</div>

Note:

---

<!-- Folie 26 -->

## Einführung in JAVA

<p class="subtitle">Methode und Konstruktor: Ein kurzer Blick</p>

- <strong>Konstruktor</strong>
  - Baut ein neues Objekt und richtet es ein. Es Objekt ist kein primitiver Datentyp.
  - Kann Parameter/Argumente haben, wie eine Methode
  - Erneutes Aufrufen des Konstruktors erzeugt ein neues Objekt.
- <strong>Methode</strong>
  - Führt eine Aktion beliebig oft aus oder gibt Informationen zurück.

<pre><code class="language-java" data-src="../../src/hse/programmieren/block2/folien/folie026/Beispiele.java" data-region="beispiel1"></code></pre>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block2/folien/folie026/Beispiele.java" data-region="beispiel2"></code></pre>

Note:

---

## Quellen: <span>Offizielle Java-Dokumentation</span>

<p class="subtitle">Zum Nachschlagen (Java 25)</p>

<div class="cols">
<div>

<strong>API-Doku zu diesem Block</strong>

- [String](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/String.html): Texte
- [System](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/System.html): Konsole mit System.out und System.in
- [PrintStream](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/io/PrintStream.html): print() und println()
- [Scanner](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Scanner.html): Eingaben lesen

</div>
<div>

<strong>Sprache und Einstieg</strong>

- [Datentypen und Variablen](https://docs.oracle.com/javase/specs/jls/se25/html/jls-4.html) (JLS, Kapitel 4)
- [Klassen und Methoden](https://docs.oracle.com/javase/specs/jls/se25/html/jls-8.html) (JLS, Kapitel 8)
- [Startseite der Java-25-API](https://docs.oracle.com/en/java/javase/25/docs/api/index.html)
- [Alle Klassen und Interfaces](https://docs.oracle.com/en/java/javase/25/docs/api/allclasses-index.html)

</div>
</div>

Note:
