<!-- .slide: class="block-title" -->

# Block 5

### Enums, Switch, Rekursion, Strings und Records

Note:


---

<!-- Folie 96 -->

## Progress Report - Woche 6/15

- <strong>10 ECTS → 300h</strong>
- 300h / 15 Wochen = <strong>20h/Woche</strong>
- <strong>Kontaktzeit (Vorlesung / Labor):</strong>
- 6 Wochen × 8 Vorlesungsstunden × 45 min = 36<strong>h</strong>
- <strong>Bis jetzt (Woche 6):</strong>
- 6 Wochen × 20h/Woche = 120<strong>h</strong>
- <strong>Differenz (Eigenarbeit):</strong>
- 120h – 36h = 84<strong>h</strong>
- <strong>--&gt; 2,1 reguläre vollzeit Arbeitswochen</strong>

Note:

---

<!-- Folie 97 -->

## Enums

- <strong>Enum</strong>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block5/folien/folie097/Vehicle.java" data-region="folie"></code></pre>

Note:

---

<!-- Folie 98 -->

## Enums

- <strong>Enum</strong>

<img src="img/d90751d32c.png" alt="">

Note:

---

<!-- Folie 99 -->

## Enums

- <strong>Enum</strong>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block5/folien/folie099/Vehicle.java" data-region="folie"></code></pre>

Note:

---

<!-- Folie 100 -->

## Enums

- <strong>Enum</strong>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block5/folien/folie100/Car.java" data-region="folie"></code></pre>

Note:

---

<!-- Folie 101 -->

## Enums

- <strong>Enum</strong>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block8/examples/IgnitionState.java" data-region="folie101"></code></pre>

Note:

---

<!-- Folie 102 -->

## Switch

- Die andere Art IF

- Um Enums im Einsatz zu sehen, müssen wir noch ein Schritt zurück gehen

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4deep/switchexpressions/SwitchExample.java" data-region="folie102"></code></pre>

Note:

---

<!-- Folie 103 -->

## Switch

- Die andere Art IF

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4deep/switchexpressions/SwitchExample.java" data-region="folie103"></code></pre>

Note:

---

<!-- Folie 104 -->

## Switch

- Die andere Art IF

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4deep/switchexpressions/SwitchExample.java" data-region="folie104"></code></pre>

Note:

---

<!-- Folie 105 -->

## Switch

- STANDARD vs. default

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4deep/switchexpressions/SwitchExample.java" data-region="folie103"></code></pre>

Note:

---

<!-- Folie 106 -->

## Switch

- STANDARD vs. default

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4deep/switchexpressions/SwitchExample.java" data-region="folie106"></code></pre>

Note:

---

<!-- Folie 107 -->

## Enums

- <strong>Enum</strong>
  - <strong>Vorteile</strong>
    - Typsicherheit,
    - Lesbarkeit,
    - (Ab)zählbarkeit bzw. Endlichkeit/Kein String "Chaos"
  - <strong>Nachteile</strong>
    - Flexibilität

<img src="img/be45e17e23.png" alt="">

- https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.9

Note:

---

<!-- Folie 108 -->

## ENUMs

- <strong>Übung</strong>
    - Wandle das if-else Konstrukt in eine Switch Expression mit Enums um.

<pre><code class="language-java" data-src="../../src/hse/programmieren/block5/aufgaben/IfToSwitch.java" data-region="folie108"></code></pre>

Note:

---

<!-- Folie 109 -->

## ENUMs

- <strong>Zurück zur Hausaufgabe vor 2 Wochen</strong>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block5/folien/folie109/Car.java" data-region="folie"></code></pre>

Note:

---

<!-- Folie 110 -->

## ENUMs

- <strong>Übungsaufgabe (JETZT)</strong>
    - Implementiere eine Enum-Klasse, welche Kleinwagen, Limousine, SUV und Sportwagen als Werte hält.
    - Implementiere eine Klasse, die eine Funktion hat, welche Mietpreise berechnet.
      - Die Mietpreise ergeben sich, wie folgt:
        - Kleinwagen 39.99 €
        - Limousine 79.99 €
        - SUV 99.99 €
        - Sportwagen 149.99 €

Note:

---

<!-- Folie 111 -->

## Rekursion und Text Operationen: <span>Rekursion</span>

- <strong>Arbeit mit Text/String</strong>
    - String Klasse und Methoden
    - Transformationen
    - Verkettung und Aufspaltung

Note:

---

<!-- Folie 112 -->

## Rekursion und Text Operationen: <span>Rekursion</span>

- <strong>Arbeit mit Text/String</strong>
    - String Klasse und Methoden
    - Transformationen
    - Verkettung und Aufspaltung

<pre><code class="language-java" data-src="../../src/hse/programmieren/block5/folien/folie112/Beispiele.java" data-region="beispiel1"></code></pre>

Note:

---

<!-- Folie 113 -->

## Rekursion und Text Operationen: <span>Rekursion</span>

<div class="cols">
<div>

- <strong>Arbeit mit Text/String</strong>

```java
text.length()
```

```java
text.charAt(0)
```

```java
text.substring(0,1)
```

```java
text.toLowerCase()
```

```java
text.toUpperCase()
```

</div>
<div>

```java
text.equals("Hi")
```

```java
text.contains("Hi")
```

```java
text.startsWith("h")
```

```java
text.indexOf("e")
```

```java
text.isEmpty()
```

</div>
</div>

Note:

---

<!-- Folie 114 -->

## Rekursion und Text Operationen: <span>Rekursion</span>

- <strong>Arbeit mit Text/String</strong>

```java
text.replace("e", "X")
```

```java
text.split(" ")
```

```java
text.repeat(10)
```

Note:

---

<!-- Folie 115 -->

## Rekursion und Text Operationen: <span>Rekursion</span>

- <strong>Rekursion in einem Satz</strong>
- Eine Funktion löst ein Problem, indem sie sich selbst auf kleinere Teilprobleme anwendet.
- <strong>Kernidee:</strong> Teile-und-Herrsche
- <strong>Drei Muss-Regeln</strong>
    - <strong>Basisfall</strong> ohne weiteren Aufruf
    - <strong>Fortschritt</strong> hin zum Basisfall
    - <strong>Alle Eingaben</strong> sind abgedeckt
- <strong>Call-Stack:</strong> Jeder Aufruf „merkt“ sich Kontext -&gt; wird nach Rückkehr fortgesetzt

Note:

---

<!-- Folie 116 -->

## Rekursion und Text Operationen: <span>Text Operationen</span>

<div class="cols">
<div>

- <strong>Rekursion im Einsatz</strong>
    - Problem wird bei jedem Aufruf „kleiner“ (n-&gt;n-1)

<pre><code class="language-java" data-src="../../src/hse/programmieren/block5/folien/folie116/Beispiele.java" data-region="member1"></code></pre>

</div>
<div>

- <strong>Vorsicht:</strong> Kein Basisfall -&gt; Endlosschleife -&gt; Stackoverflow

</div>
</div>

Note:

---

<!-- Folie 117 -->

## Rekursion und Text Operationen: <span>Text Operationen</span>

<div class="cols">
<div>

- <strong>Rekursion vs. Iteration</strong>
- Beide ist korrekt, jedoch ist rekursiv ist oft „mathematisch“ näher dran, iterativ meist ressourcenschonender

<pre><code class="language-java" data-src="../../src/hse/programmieren/block5/RecursionVsIteration.java" data-region="folie117"></code></pre>

</div>
<div>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block5/RecursionVsIteration.java" data-region="folie117b"></code></pre>

</div>
</div>

Note:

---

<!-- Folie 118 -->

## Rekursion und Text Operationen: <span>Text Operationen</span>

- <strong>Rekursion vs. Iteration</strong>

| Aspekt | Rekursion | Iteration |
|---|---|---|
| Gedanke | Teile-und-Herrsche | Wiederholung per Schleife |
| Lesbarkeit | Natürlich bei hierarchischen Problemen | Klar bei linearen Abläufen |
| Leistung | Overhead pro Aufruf (langsamer) | Kein Overhead (schneller) |
| Speicher | Stack-Nutzung, Tiefe ist begrenzt | Konstant |
| Debugging | Kelle schwer nachzuverfolgen | Schritt für Schritt sehr klar |


Note:

---

<!-- Folie 119 -->

## Rekursion und Text Operationen: <span>Text Operationen</span>

- <strong>Rekursion</strong>
- <strong>+ Vorteile</strong>
    - Elegant &amp; kurz bei Baum/Hierarchie-Problemen
    - Spiegelt oft natürliche Problemstruktur
    - Gute Passform für Divide-and-Conquer
- <strong>– Nachteile</strong>
    - Stack-Overflows bei tiefer Rekursion
    - Mehr Speicher durch Aufrufstapel
    - Debugging kniffliger

Note:

---

<!-- Folie 120 -->

## Rekursion und Text Operationen: <span>Text Operationen</span>

- <strong>Iteration</strong>
- <strong>+ Vorteile</strong>
    - Weniger Speicher, schneller bei linearen Aufgaben
    - Kein Stack-Overflow-Risiko
    - Einfaches Debugging
- <strong>– Nachteile</strong>
    - Für rekursive Strukturen oft umständlicher
    - Schleifen-Fehler (off-by-one) wahrscheinlicher
    - Zustand/Indizes manuell verwalten

Note:

---

<!-- Folie 121 -->

## Rekursion und Text Operationen: <span>Text Operationen</span>

- <strong>Aufgaben</strong>
    - Erstelle ein Palindrom für ein ganzes Wort (z.B. OTTO)
    - Erstelle ein Camelcase nach jedem Buchstaben (z.B. oTtO)

Note:

---

<!-- Folie 122 -->

## IMMUTABILITY: <span>records</span>

<img src="img/f7c9adc76e.png" alt="">

Note:

---

<!-- Folie 123 -->

## IMMUTABILITY: <span>records</span>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block5/folien/folie123/ClassicCar.java" data-region="folie"></code></pre>

Note:

---

<!-- Folie 124 -->

## IMMUTABILITY: <span>records</span>

<img src="img/55c706f86c.png" alt="">

Note:

---

<!-- Folie 125 -->

## CHEATSHEET

- <strong>QR Code</strong>

<img src="img/9a5d95a1a8.png" alt="">

Note:

---

## Quellen: <span>Offizielle Java-Dokumentation</span>

<p class="subtitle">Zum Nachschlagen (Java 25)</p>

<div class="cols">
<div>

<strong>API-Doku zu diesem Block</strong>

- [String](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/String.html): alle Textmethoden
- [StringBuilder](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/StringBuilder.html): Texte schrittweise aufbauen
- [Enum](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Enum.html): values(), name(), ordinal()
- [Record](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Record.html): Basis aller Records
- [StackOverflowError](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/StackOverflowError.html): zu tiefe Rekursion

</div>
<div>

<strong>Sprache und Einstieg</strong>

- [Enums und Records](https://docs.oracle.com/javase/specs/jls/se25/html/jls-8.html) (JLS, Kapitel 8)
- [switch und yield](https://docs.oracle.com/javase/specs/jls/se25/html/jls-14.html) (JLS, Kapitel 14)
- [switch als Ausdruck](https://docs.oracle.com/javase/specs/jls/se25/html/jls-15.html) (JLS, Kapitel 15)
- [Startseite der Java-25-API](https://docs.oracle.com/en/java/javase/25/docs/api/index.html)
- [Alle Klassen und Interfaces](https://docs.oracle.com/en/java/javase/25/docs/api/allclasses-index.html)

</div>
</div>

Note:
