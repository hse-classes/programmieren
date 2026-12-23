## Rechnen
<pre><code class="language-java" data-src="../../src/hse/programmieren/block3/cheatsheet/CheatSheet.java" data-region="rechnen"></code></pre>

**Reihenfolge:** Klammern, dann `*` `/` `%`, dann `+` `-`. Sonst von links nach rechts.

> **Achtung:** `int / int` schneidet die Nachkommastellen ab. Für ein genaues Ergebnis muss mindestens eine Zahl `double` sein.

## Zuweisen
| Kurz | Lang |
|---|---|
| `x += 3` | `x = x + 3` |
| `x -= 3` | `x = x - 3` |
| `x *= 3` | `x = x * 3` |
| `x /= 3` | `x = x / 3` |
| `x %= 3` | `x = x % 3` |
| `x++` oder `++x` | `x = x + 1` |
| `x--` oder `--x` | `x = x - 1` |

<pre><code class="language-java" data-src="../../src/hse/programmieren/block3/cheatsheet/CheatSheet.java" data-region="inkrement"></code></pre>

`++a` erhöht **vor** dem Verwenden, `a++` erst **danach**.

## Vergleichen
Das Ergebnis ist immer ein `boolean`.

| Operator | Bedeutung | Beispiel |
|---|---|---|
| `==` | gleich | `speed == 50` |
| `!=` | ungleich | `fuel != 0` |
| `>` `<` | größer, kleiner | `age > 18` |
| `>=` | größer oder gleich | `km >= 50000` |
| `<=` | kleiner oder gleich | `fuel <= 10` |

> **Achtung:** `=` weist zu, `==` vergleicht. Texte vergleichst du mit `text.equals("Diesel")`, nicht mit `==`.

## Verknüpfen
| Operator | Bedeutung |
|---|---|
| `&&` | **und:** beide müssen wahr sein |
| <code>&#124;&#124;</code> | **oder:** mindestens eins ist wahr |
| `!` | **nicht:** kehrt den Wert um |

| A | B | A `&&` B | A <code>&#124;&#124;</code> B | `!`A |
|---|---|---|---|---|
| true | true | **true** | **true** | false |
| true | false | false | **true** | false |
| false | true | false | **true** | **true** |
| false | false | false | false | **true** |

- `!` bindet am stärksten, dann `&&`, dann `||`. Im Zweifel Klammern setzen.
- Steht das Ergebnis schon links fest, wird der rechte Teil **nicht mehr ausgewertet**.

## Verzweigen mit if
<pre><code class="language-java" data-src="../../src/hse/programmieren/block3/cheatsheet/CheatSheet.java" data-region="ifElse"></code></pre>

- Es läuft **genau ein** Zweig: der erste, dessen Bedingung stimmt
- `else if` und `else` sind optional
- Mehrere einzelne `if` werden dagegen **alle** geprüft

## Bedingungen kombinieren
<pre><code class="language-java" data-src="../../src/hse/programmieren/block3/cheatsheet/CheatSheet.java" data-region="kombinieren"></code></pre>

## Nützliche Muster
<pre><code class="language-java" data-src="../../src/hse/programmieren/block3/cheatsheet/CheatSheet.java" data-region="bereich"></code></pre>

| Statt | Besser |
|---|---|
| `if (ready == true)` | `if (ready)` |
| `if (ready == false)` | `if (!ready)` |
| `13 <= age <= 19` | `age >= 13 && age <= 19` |

## Typische Fehler
- `if (x > 5);` mit Semikolon: der Block danach läuft immer
- `{ }` weggelassen: nur die erste Zeile gehört zum `if`
- Reihenfolge bei `else if` falsch: `speed > 30` vor `speed > 50` fängt alles ab
- Grenzwerte vergessen: Was passiert bei genau 50?
