## Begriffe
| Begriff | Bedeutung |
|---|---|
| `extends` | erbt von **einer** Klasse („ist ein“) |
| `implements` | erfüllt **beliebig viele** Interfaces („kann“) |
| `abstract` | unfertig, muss ergänzt werden |
| `super` | Zugriff auf die Oberklasse |
| `protected` | sichtbar im Package und in Subklassen |
| `@Override` | Compiler prüft, ob wirklich überschrieben wird |

**Polymorphie:** Gleicher Aufruf, unterschiedliches Verhalten. Welche Methode läuft, entscheidet das tatsächliche Objekt zur Laufzeit.

## Abstrakte Oberklasse
<pre><code class="language-java" data-src="../../src/hse/programmieren/block6/cheatsheet/Vehicle.java" data-region="basis"></code></pre>

- Kein `new Vehicle(4)` möglich
- Darf fertige **und** abstrakte Methoden haben

## Interface: der Vertrag
<pre><code class="language-java" data-src="../../src/hse/programmieren/block6/cheatsheet/Chargeable.java" data-region="interface"></code></pre>

- Methoden sind automatisch `public`
- Keine Eigenschaften, die sich je Objekt ändern

## Subklasse
<pre><code class="language-java" data-src="../../src/hse/programmieren/block6/cheatsheet/ElectricCar.java" data-region="subklasse"></code></pre>

> `super(...)` muss aufgerufen werden, wenn die Oberklasse keinen Konstruktor ohne Parameter hat.

## Polymorphie nutzen
<pre><code class="language-java" data-src="../../src/hse/programmieren/block6/cheatsheet/CheatSheet.java" data-region="polymorphie"></code></pre>

Genauso möglich: `Set<Vehicle>`, `Map<String, Chargeable>`

## instanceof und Casting
<pre><code class="language-java" data-src="../../src/hse/programmieren/block6/cheatsheet/CheatSheet.java" data-region="casting"></code></pre>

> Passt der Typ beim Cast nicht, gibt es eine `ClassCastException`. Deshalb vorher mit `instanceof` prüfen.

## Overload: gleicher Name, andere Parameter
<pre><code class="language-java" data-src="../../src/hse/programmieren/block6/cheatsheet/CheatSheet.java" data-region="overload"></code></pre>

## Overload oder Override?
| | Overload | Override |
|---|---|---|
| Deutsch | überladen | überschreiben |
| Name | gleich | gleich |
| Parameter | **unterschiedlich** | **gleich** |
| Wo | meist in derselben Klasse | in der Subklasse |
| Entschieden | beim Kompilieren | zur Laufzeit |

## Abstrakte Klasse oder Interface?
| | Abstrakte Klasse | Interface |
|---|---|---|
| Beschreibt | was etwas **ist** | was etwas **kann** |
| Eigenschaften | ja | nur Konstanten |
| Konstruktor | ja | nein |
| Anzahl | eine | beliebig viele |
| Beispiel | `Vehicle` | `Chargeable` |

## Schritt für Schritt
1. Gemeinsame **Eigenschaften** finden
2. Gemeinsames **Verhalten** finden
3. Beides in eine (abstrakte) **Oberklasse** ziehen
4. Subklassen mit `extends`, Aufruf von `super(...)`
5. **Fähigkeiten** einzelner Klassen als Interface

Probe: „Ein E-Auto **ist ein** Fahrzeug“ passt. „Ein Fahrrad ist ein Flugzeug“ nicht, also kein `extends`.
