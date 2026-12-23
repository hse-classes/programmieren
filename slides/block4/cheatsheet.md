## Schleifen
<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/cheatsheet/CheatSheet.java" data-region="schleifen"></code></pre>

- `for`: Anzahl oder Bereich ist bekannt
- `while`: warten, bis etwas eintritt
- `do while`: wie `while`, läuft aber mindestens einmal
- `break` verlässt die Schleife, `continue` springt zur nächsten Runde

## Arrays: feste Größe
<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/cheatsheet/CheatSheet.java" data-region="arrays"></code></pre>

## Welche Collection?
| Typ | Eigenschaft |
|---|---|
| `ArrayList` | Reihenfolge, Zugriff per Index, wächst mit |
| `HashSet` | keine Duplikate, keine feste Reihenfolge |
| `HashMap` | Schlüssel → Wert, Schlüssel eindeutig |
| `ArrayBlockingQueue` | Warteschlange (FIFO), feste Kapazität |

Anlegen: `ArrayList<String> cars = new ArrayList<>();`

In `< >` steht nie ein primitiver Typ, also `Integer` statt `int`.

## Wichtige Methoden
| Typ | Methoden |
|---|---|
| Array | `a[i]`, `a.length` |
| `ArrayList` | `add(x)`, `get(i)`, `set(i, x)`, `remove(x)`, `getFirst()`, `getLast()` |
| `HashSet` | `add(x)`, `remove(x)` |
| `HashMap` | `put(k, v)`, `get(k)`, `remove(k)`, `containsKey(k)`, `containsValue(v)` |
| Queue | `add(x)`; ansehen: `peek()`; entnehmen: `poll()` |
| alle außer Array | `size()`, `isEmpty()` |

`peek()` und `poll()` liefern `null`, wenn die Queue leer ist. `element()` und `remove()` werfen dann eine Exception.

## Durchlaufen
<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/cheatsheet/CheatSheet.java" data-region="durchlaufen"></code></pre>

Mit Index (`i < cars.size()`), wenn du die Position brauchst oder rückwärts gehst.

## Klasse: der Bauplan
<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/cheatsheet/Car.java" data-region="klasse"></code></pre>

## Objekt: nach dem Bauplan gebaut
<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/cheatsheet/CheatSheet.java" data-region="objekte"></code></pre>

- `this`: das aktuelle Objekt
- `static`: **ein** Wert für die ganze Klasse statt je Objekt

## Sichtbarkeit
| Zugriff aus | public | protected | (ohne) | private |
|---|---|---|---|---|
| gleicher Klasse | ✓ | ✓ | ✓ | ✓ |
| gleichem Package | ✓ | ✓ | ✓ | – |
| Subklasse, anderes Package | ✓ | ✓ | – | – |
| überall | ✓ | – | – | – |

**Kapselung:** Eigenschaften `private`, Zugriff über Methoden.

## Typen umwandeln
<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/cheatsheet/CheatSheet.java" data-region="umwandeln"></code></pre>

> **Primitiv** (`int`): Variable enthält den Wert, `==` vergleicht Werte. **Referenz** (`Integer`, `String`, `Car`): Variable enthält die Adresse. `==` vergleicht Adressen, `equals()` den Inhalt.

## Zahlen-Fallen
| Code | Ergebnis |
|---|---|
| `3 / 2` | `1`, Nachkommastellen weg |
| `3 / (double) 2` | `1.5` |
| `1 + 2 + "a"` | `"3a"`, von links nach rechts |
| `"a" + 1 + 2` | `"a12"` |
| `Integer.MAX_VALUE + 1` | Überlauf: `Integer.MIN_VALUE` |
| `byte + byte` | ergibt `int` |

## Startwerte
| | Eigenschaft (Feld) | Array-Element |
|---|---|---|
| Zahlen | `0` | `0` |
| `boolean` | `false` | `false` |
| Referenztypen | `null` | `null` |

**Lokale Variablen** in Methoden haben **keinen** Startwert, du musst sie vor dem Lesen selbst setzen.

## Typische Fehler
- `i <= a.length`: Index endet bei `length - 1`
- Endlosschleife: Zähler in `while` nicht verändert
- `NullPointerException`: Methode auf `null` aufgerufen
- Auf eine volle Queue `add()` aufgerufen: `IllegalStateException`
