## Vom Einfall zum Programm
1. **Idee** in einem Satz: Fabriksimulation, die Fahrzeuge baut
2. **Befehle** sammeln: Was kann man tun?
3. **Daten** finden: Was muss das Programm sich merken?
4. **Klassen** aufteilen: Jede hat genau eine Aufgabe
5. **Grundgerüst** bauen, das startet und sich beenden lässt
6. **Einen** Befehl nach dem anderen ergänzen und testen

## Aufteilung
| Typ | Aufgabe |
|---|---|
| `Color`, `Engine` | feste Auswahl (`enum`) |
| `Vehicle` | Daten eines Fahrzeugs (`record`) |
| `Command` | alle Befehle, Text → Befehl |
| `VehicleManager` | gebaute Fahrzeuge verwalten |
| `main` | Schleife: einlesen, ausführen, wiederholen |

## Daten
<pre><code class="language-java" data-src="../../src/hse/programmieren/block9/cheatsheet/Color.java" data-region="daten"></code></pre>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block9/cheatsheet/Engine.java" data-region="daten"></code></pre>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block9/cheatsheet/Vehicle.java" data-region="daten"></code></pre>

## Befehle
<pre><code class="language-java" data-src="../../src/hse/programmieren/block9/cheatsheet/CheatSheet.java" data-region="befehle"></code></pre>

`trim()` entfernt Leerzeichen, `toLowerCase()` macht `EXIT` und `exit` gleich.

## Fahrzeuge verwalten
<pre><code class="language-java" data-src="../../src/hse/programmieren/block9/cheatsheet/VehicleManager.java" data-region="manager"></code></pre>

Die Liste ist `private`: Von außen geht es nur über die Methoden.

## Die Spielschleife
<pre><code class="language-java" data-src="../../src/hse/programmieren/block9/cheatsheet/CheatSheet.java" data-region="schleife"></code></pre>

**Prinzip fast jedes Spiels:** Eingabe lesen → Zustand ändern → Ergebnis zeigen → von vorn

## Sicher einlesen
<pre><code class="language-java" data-src="../../src/hse/programmieren/block9/cheatsheet/CheatSheet.java" data-region="einlesen"></code></pre>

> Zahlen mit `Integer.parseInt(scanner.nextLine())` einlesen. So bleibt kein Enter stehen, und Fehleingaben fängst du als `NumberFormatException`.

## Was du wo wiederfindest
| Baustein | Block |
|---|---|
| Ein- und Ausgabe | 2 |
| Schleifen, Listen, Klassen | 4 |
| Enum, `switch`, Record, Strings | 5 |
| Vererbung für Fahrzeugtypen | 6 |
| Fehleingaben abfangen | 7 |
| Spielstand in Datei speichern | 8 |

## Ideen zum Erweitern
- **Zufall:** `new Random().nextInt(6) + 1` würfelt 1 bis 6
- **Geld:** Bauen kostet, Verkaufen bringt etwas ein
- **Lager:** Teile sind begrenzt und müssen bestellt werden
- **Spielstand:** beim Beenden speichern, beim Start laden

## Checkliste vor der Abgabe
- Startet das Programm, und beendet es sich mit `exit`?
- Was passiert bei falscher Eingabe oder nur Enter?
- Hat jede Klasse nur eine Aufgabe?
- Sind Namen verständlich und Eigenschaften `private`?
