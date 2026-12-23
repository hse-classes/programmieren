## Enum: feste Auswahl
<pre><code class="language-java" data-src="../../src/hse/programmieren/block5/cheatsheet/CheatSheet.java" data-region="enum"></code></pre>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block5/cheatsheet/CheatSheet.java" data-region="enumNutzen"></code></pre>

- **Vorteil:** Tippfehler findet schon der Compiler
- **Nachteil:** neue Werte nur durch Ändern des Codes
- `valueOf` mit unbekanntem Namen wirft eine `IllegalArgumentException`

## Switch mit Enum
<pre><code class="language-java" data-src="../../src/hse/programmieren/block5/cheatsheet/CheatSheet.java" data-region="switchEnum"></code></pre>

Sind alle Enum-Werte abgedeckt, ist kein `default` nötig. Kommt später ein Wert dazu, meldet der Compiler die Lücke.

## Switch mit Block und yield
<pre><code class="language-java" data-src="../../src/hse/programmieren/block5/cheatsheet/CheatSheet.java" data-region="switchYield"></code></pre>

## Record: unveränderliche Daten
<pre><code class="language-java" data-src="../../src/hse/programmieren/block5/cheatsheet/CheatSheet.java" data-region="record"></code></pre>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block5/cheatsheet/CheatSheet.java" data-region="recordNutzen"></code></pre>

- Konstruktor, Zugriffsmethoden, `equals()`, `hashCode()` und `toString()` gibt es automatisch
- Werte sind `final`. Zum Ändern ein neues Objekt anlegen.

## String-Methoden
Beispiele mit `String text = "Hallo";`

| Aufruf | Ergebnis |
|---|---|
| `text.length()` | `5` |
| `text.charAt(0)` | `'H'` |
| `text.substring(1, 3)` | `"al"` (Ende zählt nicht mit) |
| `text.toUpperCase()` | `"HALLO"` |
| `text.toLowerCase()` | `"hallo"` |
| `text.indexOf("l")` | `2` (`-1` = nicht gefunden) |
| `text.contains("all")` | `true` |
| `text.startsWith("Ha")` | `true` |
| `text.equals("hallo")` | `false` |
| `text.isEmpty()` | `false` |
| `text.replace("l", "L")` | `"HaLLo"` |
| `"a,b".split(",")` | Array mit `"a"` und `"b"` |
| `"ab".repeat(2)` | `"abab"` |

> **Strings sind unveränderlich.** `text.toUpperCase();` allein bewirkt nichts, richtig ist `text = text.toUpperCase();`

## Rekursion
Eine Methode löst ein Problem, indem sie sich selbst mit einem **kleineren** Teilproblem aufruft.

<pre><code class="language-java" data-src="../../src/hse/programmieren/block5/cheatsheet/CheatSheet.java" data-region="rekursion"></code></pre>

1. **Basisfall:** endet ohne weiteren Aufruf
2. **Fortschritt:** jeder Aufruf kommt dem Basisfall näher
3. **Alle Eingaben** sind abgedeckt (hier: was ist mit `n < 0`?)

> Ohne erreichbaren Basisfall endet das Programm mit einem `StackOverflowError`.

## Text rekursiv umdrehen
<pre><code class="language-java" data-src="../../src/hse/programmieren/block5/cheatsheet/CheatSheet.java" data-region="umdrehen"></code></pre>

## Dasselbe als Schleife
<pre><code class="language-java" data-src="../../src/hse/programmieren/block5/cheatsheet/CheatSheet.java" data-region="iteration"></code></pre>

| | Rekursion | Iteration |
|---|---|---|
| Stark bei | Bäumen, Hierarchien | linearen Abläufen |
| Speicher | wächst pro Aufruf | konstant |
| Tempo | etwas langsamer | schneller |
| Debugging | schwieriger | einfacher |
