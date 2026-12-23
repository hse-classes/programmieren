## Aufbau eines Programms
<pre><code class="language-java" data-src="../../src/hse/programmieren/block2/folien/folie014/VehicleApplication.java" data-region="folie"></code></pre>

| Baustein | Bedeutung |
|---|---|
| `package` | Ort (Ordner) der Klasse, steht ganz oben |
| `import` | macht Klassen aus anderen Paketen nutzbar |
| `public` | von überall sichtbar |
| `class` | Bauplan, heißt wie die Datei |
| `static` | gehört zur Klasse, nicht zu einem Objekt |
| `void` | Methode gibt nichts zurück |
| `main` | hier startet das Programm |
| `String[] args` | Startparameter |
| `{ }` | Anfang und Ende eines Blocks |
| `;` | Ende einer Anweisung |

## Vom Code zum laufenden Programm
`Auto.java` → **Compiler** (`javac`) → `Auto.class` mit **Bytecode** → **JVM** → Maschinencode

Den Bytecode versteht jede JVM, deshalb läuft das Programm auf Windows, macOS und Linux.

## Variablen
<pre><code class="language-java" data-src="../../src/hse/programmieren/block2/cheatsheet/CheatSheet.java" data-region="variablen"></code></pre>

## Datentypen
| Typ | Inhalt | Wertebereich |
|---|---|---|
| `boolean` | Wahrheitswert | `true`, `false` |
| `char` | ein Zeichen | 0 bis 65 535 (UTF-16) |
| `byte` | Ganzzahl, 8 bit | -128 bis 127 |
| `short` | Ganzzahl, 16 bit | -32 768 bis 32 767 |
| `int` | Ganzzahl, 32 bit | etwa ± 2,1 Milliarden |
| `long` | Ganzzahl, 64 bit | etwa ± 9,2 Trillionen |
| `float` | Kommazahl, 32 bit | etwa 7 Stellen genau |
| `double` | Kommazahl, 64 bit | etwa 15 Stellen genau |
| `String` | Text | **nicht primitiv**, kann `null` sein |

**Standard:** `int` für ganze Zahlen, `double` für Kommazahlen.

## Ausgabe
<pre><code class="language-java" data-src="../../src/hse/programmieren/block2/cheatsheet/CheatSheet.java" data-region="ausgabe"></code></pre>

## Eingabe
Oben in der Datei: `import java.util.Scanner;`

<pre><code class="language-java" data-src="../../src/hse/programmieren/block2/cheatsheet/CheatSheet.java" data-region="eingabe"></code></pre>

> **Achtung:** Nach `nextInt()` oder `nextDouble()` bleibt das Enter stehen. Vor dem nächsten `nextLine()` einmal zusätzlich `scanner.nextLine();` aufrufen.

## Konstruktor und Methode
<pre><code class="language-java" data-src="../../src/hse/programmieren/block2/cheatsheet/CheatSheet.java" data-region="aufruf"></code></pre>

- **Konstruktor** (`new`): baut ein neues Objekt
- **Methode** (`objekt.name()`): führt etwas aus oder liefert einen Wert, beliebig oft

## Namen
| Was | Schreibweise | Beispiel |
|---|---|---|
| Klasse | groß, CamelCase | `VehicleApplication` |
| Variable, Methode | klein, camelCase | `fuelLevel` |
| Konstante | GROSS mit `_` | `MAX_SPEED` |
| Paket | alles klein | `hse.programmieren` |

## Typische Fehler
- `;` am Zeilenende vergessen
- `string` statt `String` (Groß-/Kleinschreibung zählt)
- `'BMW'` statt `"BMW"`: einfache Anführungszeichen nur für `char`
- `float f = 1.5;` ohne `f` hinter der Zahl
- Kommazahl mit Punkt eingegeben: bei deutscher Systemsprache erwartet der `Scanner` ein Komma
