## Listen durchsuchen
<pre><code class="language-java" data-src="../../src/hse/programmieren/block8/cheatsheet/CheatSheet.java" data-region="suchen"></code></pre>

| Methode | Ergebnis |
|---|---|
| `contains(x)` | Ist `x` enthalten? |
| `indexOf(x)` | erste Position oder `-1` |
| `get(i)` | Element an Position `i` |
| `getFirst()`, `getLast()` | erstes, letztes Element |
| `size()`, `isEmpty()` | Anzahl, leer? |
| `add(x)`, `addFirst(x)` | hinten, vorne anfügen |
| `remove(x)`, `clear()` | eins, alle entfernen |
| `List.of("a", "b")` | feste Liste, **nicht änderbar** |

`List` ist das Interface, `ArrayList` die Umsetzung: `List<String> names = new ArrayList<>();`

## Sortieren
<pre><code class="language-java" data-src="../../src/hse/programmieren/block8/cheatsheet/CheatSheet.java" data-region="sortieren"></code></pre>

- Ändert die Liste selbst, liefert keine neue
- Texte: Großbuchstaben kommen vor Kleinbuchstaben
- Eigene Klassen brauchen `Comparable` oder einen `Comparator`

## compareTo
| Rückgabe | Bedeutung |
|---|---|
| negativ | `this` kommt **vor** `other` |
| `0` | gleichrangig |
| positiv | `this` kommt **nach** `other` |

Zahlen: `Double.compare(a, b)`, `Integer.compare(a, b)`. Texte: `a.compareTo(b)`

## Eigene Klasse in Listen
<pre><code class="language-java" data-src="../../src/hse/programmieren/block8/cheatsheet/Station.java" data-region="station"></code></pre>

> `contains()` und `indexOf()` nutzen `equals()`. Ohne eigenes `equals()` zählt nur **dasselbe** Objekt, nicht der gleiche Inhalt.

`equals()` und `hashCode()` immer **zusammen** überschreiben, sonst findet ein `HashSet` oder eine `HashMap` das Objekt nicht. Ein `record` bringt beides mit.

## Datei lesen
<pre><code class="language-java" data-src="../../src/hse/programmieren/block8/cheatsheet/CheatSheet.java" data-region="lesen"></code></pre>

- `new File(...)` legt keine Datei an, sondern beschreibt nur den Pfad
- Relativer Pfad: ausgehend vom Projektordner
- Fehlt die Datei: `FileNotFoundException`

## Datei schreiben
<pre><code class="language-java" data-src="../../src/hse/programmieren/block8/cheatsheet/CheatSheet.java" data-region="schreiben"></code></pre>

| Aufruf | Wirkung |
|---|---|
| `new FileWriter("a.txt")` | **überschreibt** die Datei |
| `new FileWriter("a.txt", true)` | hängt hinten an |

Zeilenumbruch selbst schreiben: `"\n"`

## Zeile in ein Objekt umwandeln
<pre><code class="language-java" data-src="../../src/hse/programmieren/block8/cheatsheet/CheatSheet.java" data-region="zerlegen"></code></pre>

## Benötigte Importe
| Paket | Klassen |
|---|---|
| `java.util` | `List`, `ArrayList`, `Collections`, `Comparator`, `Objects`, `Scanner` |
| `java.io` | `File`, `Writer`, `FileWriter`, `IOException`, `FileNotFoundException` |

## Typische Fehler
- `close()` vergessen: Text landet evtl. nicht in der Datei
- `list.get(list.size())`: letzter Index ist `size() - 1`
- Beim Durchlaufen mit `for (x : list)` löschen: `ConcurrentModificationException`
