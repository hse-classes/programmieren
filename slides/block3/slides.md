<!-- .slide: class="block-title" -->

# Block 3

### Operatoren und Verzweigungen

Note:


---

<!-- Folie 27 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

- <strong>Arithmetische Operatoren</strong>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block3/folien/folie027/Beispiele.java" data-region="beispiel1"></code></pre>

Note:

---

<!-- Folie 28 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

- <strong>Arithmetische Operatoren: Addition</strong>
- Aufgabe:

<pre><code class="language-java" data-src="../../src/hse/programmieren/block3/folien/folie028/Beispiele.java" data-region="beispiel1"></code></pre>

Note:

---

<!-- Folie 29 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

- <strong>Arithmetische Operatoren: Subtraktion</strong>
- Aufgabe:

<pre><code class="language-java" data-src="../../src/hse/programmieren/block3/folien/folie029/Beispiele.java" data-region="beispiel1"></code></pre>

Note:

---

<!-- Folie 30 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

- <strong>Arithmetische Operatoren: Multiplikation</strong>
- Aufgabe:

<pre><code class="language-java" data-src="../../src/hse/programmieren/block3/folien/folie030/Beispiele.java" data-region="beispiel1"></code></pre>

Note:

---

<!-- Folie 31 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

- <strong>Arithmetische Operatoren: Division</strong>
- Aufgabe:

<pre><code class="language-java" data-src="../../src/hse/programmieren/block3/folien/folie031/Beispiele.java" data-region="beispiel1"></code></pre>

Note:

---

<!-- Folie 32 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

- <strong>Arithmetische Operatoren: Punktrechnung vor Strichrechnung</strong>
- Aufgabe:

<pre><code class="language-java" data-src="../../src/hse/programmieren/block3/folien/folie032/Beispiele.java" data-region="beispiel1"></code></pre>

Note:

---

<!-- Folie 33 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

- <strong>Arithmetische Operatoren: Klammern setzen</strong>
- Aufgabe:

<pre><code class="language-java" data-src="../../src/hse/programmieren/block3/folien/folie033/Beispiele.java" data-region="beispiel1"></code></pre>

Note:

---

<!-- Folie 34 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

<div class="cols">
<div>

- <strong>Liste von Zuweisungsoperatoren</strong>

| Operator | Bedeutung | Langform | Beispiel |
|---|---|---|---|
| = | Zuweisung | - | x = 5 |
| += | Addition und Zuweisung | x = x + y | x += 3 |
| -= | Subtraktion und Zuweisung | x = x - y | x -= 2 |
| \*= | Multiplikation und Zuweisung | x = x \* y | x \*= 4 |
| /= | Division und Zuweisung | x = x / y | x /= 2 |
| %= | Modulo und Zuweisung | x = x % y | x %= 3 |
| ++ | Inkrement | x = x + 1 | x++ oder ++x |
| -- | Dekrement | x = x - 1 | x-- oder --x |


</div>
<div>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block3/folien/folie034/Beispiele.java" data-region="beispiel1"></code></pre>

</div>
</div>

Note:

---

<!-- Folie 35 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

- <strong>Vergleichsoperatoren</strong>

| Operator | Name | Bedeutung | Beispiel |
|---|---|---|---|
| == | Gleich | Sind beide Werte gleich? | speed == 50 |
| != | Ungleich | Sind die Werte verschieden? | fuel != 0 |
| &gt; | Größer als | Ist links größer als rechts? | age &gt; 18 |
| &lt; | Kleiner als | Ist links kleiner als rechts? | speed &lt; 130 |
| &gt;= | Größer oder gleich | Ist links ≥ rechts? | mileage &gt;= 50000 |
| &lt;= | Kleiner oder gleich | Ist links ≤ rechts? | fuel &lt;= 10 |


Note:

---

<!-- Folie 36 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

- <strong>Begriffserklärung</strong>
- <strong>Wahrheitstabelle</strong>

| Operator | Name | Bedeutung |
|---|---|---|
| &amp;&amp; | UND (AND) | Beide Bedingungen müssen erfüllt sein |
| \|\| | ODER (OR) | Mindestens eine Bedingung muss erfüllt sein |
| ! | NICHT (NOT) | Kehrt das Ergebnis um |


| A | B | A &amp;&amp; B | A \|\| B | !A | !B |
|---|---|---|---|---|---|
| true | true | true | true | false | false |
| true | false | false | true | false | true |
| false | true | false | true | true | false |
| false | false | false | false | true | true |


Note:

---

<!-- Folie 37 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

<div class="cols">
<div>

- <strong>Beispiele</strong>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block3/folien/folie037/Beispiele.java" data-region="beispiel1"></code></pre>

</div>
<div>

<img src="img/fb146653c0.png" alt="">

</div>
</div>

Note:

---

<!-- Folie 38 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

<div class="cols">
<div>

- <strong>Beispiele für Kombinationen</strong>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block3/folien/folie038/Beispiele.java" data-region="beispiel1"></code></pre>

</div>
<div>

<img src="img/0355d6c2a1.png" alt="">

</div>
</div>

Note:

---

<!-- Folie 39 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

- <strong>Aufgabe</strong>
  - # muss durch etwas ersetzt werden (durch <strong>nichts</strong> oder <strong>!</strong> Oder <strong>Vergleichsoperatoren</strong>, <strong>&amp;&amp;</strong> oder <strong>\|\|</strong>)

```java
int odometer = 50000;
int serviceInterval = 50000;

boolean hasLicense = true;
boolean engineRunning = true;
boolean warningLight = false;

boolean readyToDrive = #hasLicense # #engineRunning ## #warningLight;

boolean urgentService = #odometer # #serviceInterval # #warningLight;

System.out.println("Ready to drive: " + readyToDrive);
System.out.println("Urgent service: " + urgentService);
```

Note:

---

<!-- Folie 40 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

- <strong>If-Bedingung</strong>
  - Eine if-Anweisung ist wie eine Verzweigung im Programm: <strong>Wenn das stimmt, dann mach das!</strong>

```java
if (Bedingung) {
    // Mach das hier, WENN die Bedingung stimmt
}
```

<pre><code class="language-java" data-src="../../src/hse/programmieren/block3/folien/folie040/Beispiele.java" data-region="beispiel1"></code></pre>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block3/folien/folie040/Beispiele.java" data-region="beispiel2"></code></pre>

Note:

---

<!-- Folie 41 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

<div class="cols">
<div>

- <strong>If-Else-Bedingung</strong>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block3/folien/folie041/Beispiele.java" data-region="beispiel1"></code></pre>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block3/folien/folie041/Beispiele.java" data-region="beispiel2"></code></pre>

</div>
<div>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block3/folien/folie041/Beispiele.java" data-region="beispiel3"></code></pre>

</div>
</div>

Note:

---

<!-- Folie 42 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

- <strong>If-Else-Bedingung Verschachtelung</strong>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block3/folien/folie042/Beispiele.java" data-region="beispiel1"></code></pre>

Note:

---

<!-- Folie 43 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

- <strong>Aufgabe</strong>
- Schreibe ein oder mehrere If-Bedingungen, die prüfen ob jemand angeschnallt(ja/nein) ist UND der Motor(ja/nein) an ist

Note:

---

## Quellen: <span>Offizielle Java-Dokumentation</span>

<p class="subtitle">Zum Nachschlagen (Java 25)</p>

<div class="cols">
<div>

<strong>API-Doku zu diesem Block</strong>

- [Math](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Math.html): Runden, Potenzen, Wurzel, Minimum, Maximum
- [Boolean](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Boolean.html): Wahrheitswerte
- [String](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/String.html): Texte vergleichen mit equals()

</div>
<div>

<strong>Sprache und Einstieg</strong>

- [Ausdrücke und Operatoren](https://docs.oracle.com/javase/specs/jls/se25/html/jls-15.html) (JLS, Kapitel 15)
- [Anweisungen wie if und else](https://docs.oracle.com/javase/specs/jls/se25/html/jls-14.html) (JLS, Kapitel 14)
- [Startseite der Java-25-API](https://docs.oracle.com/en/java/javase/25/docs/api/index.html)
- [Alle Klassen und Interfaces](https://docs.oracle.com/en/java/javase/25/docs/api/allclasses-index.html)

</div>
</div>

Note:
