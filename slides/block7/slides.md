<!-- .slide: class="block-title" -->

# Block 7

### Fehler und Testen

Note:


---

<!-- Folie 145 -->

## Fehler und Testen: <span>Fehler finden und behandeln</span>

- <strong>Offensichtliche Fehler</strong>
  - Manche Fehler sind sehr schnell erkannt, vor allem wenn die IDE(Entwicklungsumgebung) einen dabei unterstützt und die Stelle rot oder orange markiert.

```java
private String value = '1';
pirvate String value = "1;
private string value = "1;"
private String value = 1;
private String value = "1";
```

Note:

---

<!-- Folie 146 -->

## Fehler und Testen: <span>Fehler finden und behandeln</span>

- <strong>Komplexe Fehler</strong>
  - Manche Fehler erkennt man nicht so leicht oder erst zu spät. Bei der Fehleranalyse kann uns der Debugger behilflich sein.
  - Durch den Debugger ist es möglich das Programm bzw. Den Thread anzuhalten und einen Blick in den Speicher der JVM zu werfen.
    - Ein Thread ist vereinfacht ausgedrückt sowas wie ein Prozess, der von der CPU abgearbeitet wird.

Note:

---

<!-- Folie 147 -->

## Fehler und Testen: <span>Exceptions behandeln</span>

- <strong>Exceptions abfangen</strong>
  - Manchmal kann es zu unerwarteten oder auch erwarteten Fehlermeldungen führen. Diese können wir kontrolliert abfangen ohne das unser Programm beendet wird.

<pre><code class="language-java" data-src="../../src/hse/programmieren/block7/folien/folie147/Beispiele.java" data-region="beispiel1"></code></pre>

Note:

---

<!-- Folie 148 -->

## Fehler und Testen: <span>Exceptions behandeln</span>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block7/folien/folie148/Beispiele.java" data-region="beispiel1"></code></pre>

Note:

---

<!-- Folie 149 -->

## Fehler und Testen: <span>Exceptions behandeln</span>

- <strong>Exceptions werfen</strong>
  - Durch Exceptions kann der Fluss unterbrochen werden, nicht nur von der Methode, sondern vom ganzen Programm.

<pre><code class="language-java" data-src="../../src/hse/programmieren/block7/folien/folie149/Beispiele.java" data-region="beispiel1"></code></pre>

Note:

---

<!-- Folie 150 -->

## Fehler und Testen: <span>Exceptions BEHANDELN</span>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block7/folien/folie150/Beispiele.java" data-region="beispiel1"></code></pre>

Note:

---

<!-- Folie 151 -->

## Fehler und Testen: <span>Hausaufgaben</span>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block7/exercise/Hausi.java" data-region="folie151"></code></pre>

- <strong>Hausis</strong>

Note:

---

## Quellen: <span>Offizielle Java-Dokumentation</span>

<p class="subtitle">Zum Nachschlagen (Java 25)</p>

<div class="cols">
<div>

<strong>API-Doku zu diesem Block</strong>

- [Exception](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Exception.html): Oberklasse der Exceptions
- [RuntimeException](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/RuntimeException.html): Exceptions ohne catch-Pflicht
- [Throwable](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Throwable.html): getMessage(), printStackTrace()
- [InputMismatchException](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/InputMismatchException.html): falsche Scanner-Eingabe
- [NullPointerException](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/NullPointerException.html): Zugriff auf null
- [IllegalArgumentException](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/IllegalArgumentException.html): ungültiger Parameter

</div>
<div>

<strong>Sprache und Einstieg</strong>

- [Exceptions](https://docs.oracle.com/javase/specs/jls/se25/html/jls-11.html) (JLS, Kapitel 11)
- [try, catch, finally und throw](https://docs.oracle.com/javase/specs/jls/se25/html/jls-14.html) (JLS, Kapitel 14)
- [Startseite der Java-25-API](https://docs.oracle.com/en/java/javase/25/docs/api/index.html)
- [Alle Klassen und Interfaces](https://docs.oracle.com/en/java/javase/25/docs/api/allclasses-index.html)

</div>
</div>

Note:
