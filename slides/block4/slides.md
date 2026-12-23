<!-- .slide: class="block-title" -->

# Block 4

### Schleifen, Collections und Klassen

Note:


---

<!-- Folie 44 -->

## Progress Report - Woche 4/15

- <strong>10 ECTS → 300h</strong>
- 300h / 15 Wochen = <strong>20h/Woche</strong>
- <strong>Kontaktzeit (Vorlesung / Labor):</strong>
- 4 Wochen × 8 Vorlesungsstunden × 45 min = <strong>24h</strong>
- <strong>Bis jetzt (Woche 4):</strong>
- 4 Wochen × 20h/Woche = <strong>80h</strong>
- <strong>Differenz (Eigenarbeit):</strong>
- 80h – 24h = <strong>56h</strong>
- <strong>--&gt; 1,4 reguläre vollzeit Arbeitswochen</strong>

Note:

---

<!-- Folie 45 -->

## Wiederholungen programmieren: <span>Schleifen</span>

<div class="cols">
<div>

- <strong>For-Schleifen</strong>
  - Eine Schleife ist wie ein Befehl an das Programm<strong>: Mach das X-mal!</strong> oder <strong>Mach das, bis eine Bedingung erfüllt ist.</strong>

```java
for (Start; Bedingung; Schritt) {
    // Code, der wiederholt wird
}
```

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie045/Beispiele.java" data-region="beispiel1"></code></pre>

</div>
<div>

<img src="img/0dee6106b9.png" alt="">

</div>
</div>

Note:

---

<!-- Folie 46 -->

## Wiederholungen programmieren: <span>Schleifen</span>

- <strong>Aufgabe</strong>
  - Ersetze die #s durch durch eine Startvariable, Bedingung sowie nächsten Schritt

```java
int maxTank = 50;
int currentFuel = 15;

System.out.println("Tanken von " + currentFuel + " auf " + maxTank + " Liter:");

for (#; #; #) {
    System.out.println(fuel + " Liter");
}

System.out.println("Tank voll!");
```

Note:

---

<!-- Folie 47 -->

## Wiederholungen programmieren: <span>Schleifen</span>

<div class="cols">
<div>

- <strong>While-Schleifen</strong>

```java
while (Bedingung) {
    // Code, der wiederholt wird
}
```

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie047/Beispiele.java" data-region="beispiel1"></code></pre>

</div>
<div>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie047/Beispiele.java" data-region="beispiel2"></code></pre>

<img src="img/cd509fe9a8.png" alt="">

<img src="img/0dee6106b9.png" alt="">

</div>
</div>

Note:

---

<!-- Folie 48 -->

## Wiederholungen programmieren: <span>Schleifen</span>

<div class="cols">
<div>

- Unterschied zwischen <strong>While</strong> und <strong>For</strong>
  - <strong>For-Schleife</strong>
    - Wenn du weißt WIE OFT oder von WO bis WO
      - Zählen von 1 bis 10
      - Alle 4 Reifen prüfen
      - Jeden Kilometer von 0 bis 100
  - <strong>While-Schleife</strong>
    - Wenn du auf etwas WARTEST oder eine BEDINGUNG prüfst
      - Warten bis Tank voll
      - Solange Motor läuft
      - Bis Benutzer "quit" eingibt

</div>
<div>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie048/Beispiele.java" data-region="beispiel1"></code></pre>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie048/Beispiele.java" data-region="beispiel2"></code></pre>

</div>
</div>

Note:

---

<!-- Folie 49 -->

## Wiederholungen programmieren: <span>Schleifen</span>

<div class="cols">
<div>

- <strong>Do-While-Schleifen</strong>
  - Perfekt für Situationen, wo etwas MINDESTENS EINMAL passieren muss, wie ein Menü anzeigen oder nach einem Passwort fragen

</div>
<div>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie049/Beispiele.java" data-region="beispiel1"></code></pre>

</div>
</div>

Note:

---

<!-- Folie 50 -->

## Wiederholungen programmieren: <span>Schleifen</span>

<div class="cols">
<div>

- <strong>Aufgabe</strong>
  - Ein Auto hat einen Kilometerstand von 47.500 km. Das nächste Service-Intervall ist bei 50.000 km. Das Auto fährt jeden Tag 150 km.
    - Schreib eine Schleife, die bei erforderlichem Service, das auf die Konsole ausgibt.

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie050/Beispiele.java" data-region="beispiel1"></code></pre>

</div>
<div>

<img src="img/5d915cffe5.png" alt="">

</div>
</div>

Note:

---

<!-- Folie 51 -->

## Wiederholungen programmieren: <span>Schleifen</span>

<div class="cols">
<div>

- <strong>Break</strong>
  - Schleife wird sofort verlassen

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie051/Beispiele.java" data-region="beispiel1"></code></pre>

</div>
<div>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie051/Beispiele.java" data-region="beispiel2"></code></pre>

</div>
</div>

Note:

---

<!-- Folie 52 -->

## Wiederholungen programmieren: <span>Schleifen</span>

- <strong>Continue</strong>
  - Schleife macht mit der nächsten Iteration weiter

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie052/Beispiele.java" data-region="beispiel1"></code></pre>

Note:

---

<!-- Folie 53 -->

## Wiederholungen programmieren: <span>Schleifen</span>

- <strong>Aufgabe</strong>
  - Bau die <strong>For-Schleife</strong> in eine <strong>While-Schleife</strong> um und behalte <strong>continue</strong>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie052/Beispiele.java" data-region="beispiel1"></code></pre>

Note:

---

<!-- Folie 54 -->

## Wiederholungen programmieren: <span>Schleifen</span>

- <strong>Schleifen analysieren</strong>
  - Dank Debugging kannst du systematisch deines laufendes Programm untersuchen, um Fehler zu finden und zu verstehen, was Schritt für Schritt passiert.

<img src="img/6c6308baef.gif" alt="">

Note:

---

<!-- Folie 55 -->

## Datensammlungen: <span>Arrays und Collections</span>

<div class="cols">
<div>

- <strong>Arrays</strong>
  - Ein Array ist eine endliche Menge an Werten, z.B. nummerierte Parkplätze in einem Parkhaus

<img src="img/41d4b48be5.png" alt="">

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie055/Beispiele.java" data-region="beispiel1"></code></pre>

</div>
<div>

```java
public static void main(String[] args) {
```

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie055/Beispiele.java" data-region="beispiel2"></code></pre>

</div>
</div>

Note:

---

<!-- Folie 56 -->

## Datensammlungen: <span>Arrays und Collections</span>

- <strong>Arrays befüllen</strong>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie056/Beispiele.java" data-region="beispiel1"></code></pre>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie056/Beispiele.java" data-region="beispiel2"></code></pre>

Note:

---

<!-- Folie 57 -->

## Datensammlungen: <span>Arrays und Collections</span>

- <strong>Mit Arrays arbeiten</strong>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie057/Beispiele.java" data-region="beispiel1"></code></pre>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie057/Beispiele.java" data-region="beispiel2"></code></pre>

Note:

---

<!-- Folie 58 -->

## Datensammlungen: <span>Arrays und Collections</span>

- <strong>ArrayList</strong>
  - Eine Liste ist wie ein <strong>Array</strong>, aber flexibel, sie kann wachsen und schrumpfen

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie058/Beispiele.java" data-region="beispiel1"></code></pre>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie058/Beispiele.java" data-region="beispiel2"></code></pre>

Note:

---

<!-- Folie 59 -->

## Datensammlungen: <span>Arrays und Collections</span>

<div class="cols">
<div>

- <strong>Mit ArrayLists arbeiten</strong>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie059/Beispiele.java" data-region="beispiel1"></code></pre>

</div>
<div>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie059/Beispiele.java" data-region="beispiel2"></code></pre>

</div>
</div>

Note:

---

<!-- Folie 60 -->

## Datensammlungen: <span>Arrays und Collections</span>

<div class="cols">
<div>

- <strong>HashSet</strong>
  - Ein <strong>HashSet</strong> ist wie eine <strong>ArrayList</strong>, aber mit zwei wichtigen Unterschieden: Es kann nur einzigartige Elemente haben und die Reihenfolge ist nicht vorhersagbar
    - <strong>Vorsicht</strong>: Kein direkter Zugriff auf Elemente vom HashSet, warum das so ist, und wie man trotzdem an die Daten kommt, erfahren wir später.

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie060/Beispiele.java" data-region="beispiel1"></code></pre>

</div>
<div>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie060/Beispiele.java" data-region="beispiel2"></code></pre>

</div>
</div>

Note:

---

<!-- Folie 61 -->

## Datensammlungen: <span>Arrays und Collections</span>

- <strong>ArrayBlockingQueue (Queue)</strong>
  - Eine <strong>Queue</strong> ist wie eine Warteschlange - das erste Element, das hineinkommt, kommt auch als erstes wieder heraus (FIFO - First In, First Out).

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie061/Beispiele.java" data-region="beispiel1"></code></pre>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie061/Beispiele.java" data-region="beispiel2"></code></pre>

Note:

---

<!-- Folie 62 -->

## Datensammlungen: <span>Arrays und Collections</span>

- <strong>Arbeit mit ArrayBlockingQueue</strong>
  - Was bedeutet die 4 im Konstruktor?
    - Es kommt drauf an!

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie062/Beispiele.java" data-region="beispiel1"></code></pre>

Note:

---

<!-- Folie 63 -->

## Datensammlungen: <span>Arrays und Collections</span>

- <strong>HashMap</strong>
  - Eine HashMap ist wie ein Telefonbuch: du suchst nach einem einzigartigen Namen (Key) und bekommst die Telefonnummer (Value) zurück (Reihenfolge ist nicht garantiert)

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie063/Beispiele.java" data-region="beispiel1"></code></pre>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie063/Beispiele.java" data-region="beispiel2"></code></pre>

Note:

---

<!-- Folie 64 -->

## Datensammlungen: <span>Arrays und Collections</span>

<div class="cols">
<div>

- <strong>Arbeit mit HashMap</strong>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie064/Beispiele.java" data-region="beispiel1"></code></pre>

</div>
<div>

```text
Besitzer von B-MW-123: Max
Mustermann
Besitzer von X-XX-999: null
Entfernt: Tom Weber
Nach Entfernung: {B-MW-123=Max
Mustermann, A-UD-456=Anna Schmidt}
```

</div>
</div>

Note:

---

<!-- Folie 65 -->

## Collections durchlaufen: <span>Iteration und Iterator</span>

<div class="cols">
<div>

- <strong>For-Schleifen</strong>
  - Eine Schleife ist wie ein Befehl an das Programm<strong>: Mach das X-mal!</strong> oder <strong>Mach das, bis eine Bedingung erfüllt ist.</strong>

```java
for (Start; Bedingung; Schritt) {
    // Code, der wiederholt wird
}
```

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie045/Beispiele.java" data-region="beispiel1"></code></pre>

</div>
<div>

<img src="img/0dee6106b9.png" alt="">

</div>
</div>

Note:

---

<!-- Folie 66 -->

## Collections durchlaufen: <span>Iteration und Iterator</span>

<div class="cols">
<div>

- <strong>For-Schleifen</strong>
  - Eine Schleife ist wie ein Befehl an das Programm<strong>: Mach das X-mal!</strong> oder <strong>Mach das, bis eine Bedingung erfüllt ist.</strong>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie045/Beispiele.java" data-region="beispiel1"></code></pre>

</div>
<div>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie066/Beispiele.java" data-region="beispiel1"></code></pre>

</div>
</div>

Note:

---

<!-- Folie 67 -->

## Collections durchlaufen: <span>Iteration und Iterator</span>

- <strong>For-Schleifen</strong>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie067/Beispiele.java" data-region="beispiel1"></code></pre>

<img class="diagram" src="img/folie067-diagramm.png" alt="Diagramm Folie 67">

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie067/Beispiele.java" data-region="beispiel2"></code></pre>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie067/Beispiele.java" data-region="beispiel3"></code></pre>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie067/Beispiele.java" data-region="beispiel4"></code></pre>

Note:

---

<!-- Folie 68 -->

## Collections durchlaufen: <span>Iteration und Iterator</span>

- <strong>For-Schleifen</strong>

```java
for (<Typ> <ElementVar> : <Collection>) { … }
```

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie068/Beispiele.java" data-region="beispiel1"></code></pre>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie068/Beispiele.java" data-region="beispiel2"></code></pre>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie068/Beispiele.java" data-region="beispiel3"></code></pre>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie068/Beispiele.java" data-region="beispiel4"></code></pre>

Note:

---

<!-- Folie 69 -->

## Collections durchlaufen: <span>Iteration und Iterator</span>

- <strong>For-Schleifen</strong>
  - <strong>Wann verwende ich was?</strong>
    - <strong>Indexed For-Loop</strong>: wenn du die Position eines Elements brauchst, oder die Reihenfolge bestimmen möchtest (z.B. rückwärts, oder jedes zweite Element)
      - Achtung! Bei einem Index größer oder weniger als 0, wird eine Fehlermeldung geworfen
    - <strong>Enhanced For-Loop</strong>: überall dort, wo du alle Elemente einmal durchlaufen willst (häufigster Fall)
    - <strong>While-Loop mit Iterator</strong>: flexibel auf (fast) alle Mengenanwendbar, auch löschen aus der Mengen möglich oder das Zurücksetzten der Iteration
      - <strong>Achtung</strong>! Beim Aufruf des nächsten Elements, kann eine Fehlermeldung geworfen werden, wenn es kein weiteres Element gibt.

Note:

---

<!-- Folie 70 -->

## Collections durchlaufen: <span>Iteration und Iterator</span>

- <strong>For-Schleifen</strong>
  - <strong>Übungen</strong>
    - Array
      - Gib jedes zweite Auto aus
    - ArrayList
      - Gib die Autos rückwärts zurück
    - Iterator
      - Gib jedes Auto in der Liste aus, entferne jedes nach der Ausgabe
    - HashMap
      - Teuerstes Auto finden
    - HashSet
      - Duplikate erkennen

Note:

---

<!-- Folie 71 -->

## Progress Report - Woche 5/15

- <strong>10 ECTS → 300h</strong>
- 300h / 15 Wochen = <strong>20h/Woche</strong>
- <strong>Kontaktzeit (Vorlesung / Labor):</strong>
- 5 Wochen × 8 Vorlesungsstunden × 45 min = 30<strong>h</strong>
- <strong>Bis jetzt (Woche 4):</strong>
- 4 Wochen × 20h/Woche = 100<strong>h</strong>
- <strong>Differenz (Eigenarbeit):</strong>
- 100h – 30h = 70<strong>h</strong>
- <strong>--&gt; 1,75 reguläre vollzeit Arbeitswochen</strong>

Note:

---

<!-- Folie 72 -->

## Objektorienterte Programmierung: <span>Klassen und Objekte</span>

- <strong>Primitive Datentypen</strong>
  - Review
    - int, long, double, float, char, boolean, byte, short
  - Neu
    - Direkter Speicherwert, kein null
    - Typkonversion, Promotion und Narrowing
    - Autoboxing

Note:

---

<!-- Folie 73 -->

## Objektorienterte Programmierung: <span>Klassen und Objekte</span>

<div class="cols">
<div>

- <strong>Primitive Datentypen</strong>
  - Promotion

</div>
<div>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie073/Beispiele.java" data-region="beispiel1"></code></pre>

</div>
</div>

Note:

---

<!-- Folie 74 -->

## Objektorienterte Programmierung: <span>Klassen und Objekte</span>

- <strong>Primitive Datentypen</strong>
  - Narrowing

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie074/Beispiele.java" data-region="beispiel1"></code></pre>

Note:

---

<!-- Folie 75 -->

## Objektorienterte Programmierung: <span>Klassen und Objekte</span>

<div class="cols">
<div>

- <strong>Primitive Datentypen</strong>
  - Type Conversion

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie075/Beispiele.java" data-region="beispiel1"></code></pre>

</div>
<div>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie075/Beispiele.java" data-region="beispiel2"></code></pre>

</div>
</div>

Note:

---

<!-- Folie 76 -->

## Objektorienterte Programmierung: <span>Klassen und Objekte</span>

<div class="cols">
<div>

- <strong>Primitive Datentypen</strong>
  - Vorsicht!

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie076/Beispiele.java" data-region="beispiel1"></code></pre>

</div>
<div>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie076/Beispiele.java" data-region="beispiel2"></code></pre>

</div>
</div>

Note:

---

<!-- Folie 77 -->

## Objektorienterte Programmierung: <span>Klassen und Objekte</span>

- <strong>Primitive Datentypen</strong>
  - Autoboxing / Unboxing

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie077/Beispiele.java" data-region="beispiel1"></code></pre>

Note:

---

<!-- Folie 78 -->

## Objektorienterte Programmierung: <span>Klassen und Objekte</span>

- <strong>Referenz Datentypen</strong>

| Primitiver Datentyp | Default | Referenzdatentyp | Default |
|---|---|---|---|
| byte | 0 | Byte | null |
| short | 0 | Short | null |
| int | 0 | Integer | null |
| long | 0 | Long | null |
| float | 0.0f | Float | null |
| double | 0.0d | Double | null |
| char | '\\u0000' | Character | null |
| boolean | false | Boolean | null |


Note:

---

<!-- Folie 79 -->

## Objektorienterte Programmierung: <span>Klassen und Objekte</span>

- <strong>Referenz Datentypen und Primitive Datentypen</strong>
    - Primitive Datentypen speichern ihren Wert direkt auf dem Stack
    - Referenzdatentypen halten nur die Adresse, der Wert liegt im Heap
    - Primitive Datentypen haben einen Default als Feld, lokale Variablen haben keinen (Compile Error beim Bauen der Klasse)
    - Referenzdatentypen haben als Feld den Default null (NullPointerException beim Zugriff auf die Instanz), lokale Variablen haben auch hier keinen (Compile Error)
    - Primitive Datentypen: == verlgiecht Werte
    - Referenzdatentypen: == vergleicht Adressen, equals() vergleicht Inhalt

Note:

---

<!-- Folie 80 -->

## Objektorienterte Programmierung: <span>Konstruktoren und Kapselung</span>

- <strong>Referenz Datentyp am Beispiel von Integer</strong>

- "The Integer class wraps a value of the primitive type int in an object. An object of type Integer contains a single field whose type is int. In addition, this class provides several methods for converting an int to a String and a String to an int, as well as other constants and methods useful when dealing with an int."

<img src="img/e6173a33a4.png" alt="">

<img src="img/45552bf304.png" alt="">

Note:

---

<!-- Folie 81 -->

## Objektorienterte Programmierung: <span>Konstruktoren und Kapselung</span>

- <strong>Referenz Datentyp am Beispiel von Integer</strong>

```java
public static int parseInt(String s) throws NumberFormatException {
```

```java
public String toString() {
```

```java
public static int max(int a, int b) {
```

Note:

---

<!-- Folie 82 -->

## Objektorienterte Programmierung: <span>Konstruktoren und Kapselung</span>

<div class="cols">
<div>

- <strong>Eigene Klasse erstellen</strong>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie082/Car.java" data-region="folie"></code></pre>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie082b/Car.java" data-region="folie"></code></pre>

</div>
<div>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie082c/Car.java" data-region="folie"></code></pre>

</div>
</div>

Note:

---

<!-- Folie 83 -->

## Objektorienterte Programmierung: <span>Konstruktoren und Kapselung</span>

- <strong>Eigene Klasse verwenden</strong>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie083/Main.java" data-region="folie"></code></pre>

Note:

---

<!-- Folie 84 -->

## Objektorienterte Programmierung: <span>Konstruktoren und Kapselung</span>

<div class="cols">
<div>

- <strong>Eigene Klasse verändern</strong>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie084/Car.java" data-region="member1"></code></pre>

</div>
<div>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie084/Beispiele.java" data-region="beispiel1"></code></pre>

</div>
</div>

Note:

---

<!-- Folie 85 -->

## Objektorienterte Programmierung: <span>Konstruktoren und Kapselung</span>

<div class="cols">
<div>

- <strong>Konstruktor der Klasse verändern bzw. anpassen</strong>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie085/Beispiele.java" data-region="beispiel1"></code></pre>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie085/Beispiele.java" data-region="beispiel2"></code></pre>

</div>
<div>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie085/Car.java" data-region="folie"></code></pre>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/Car.java" data-region="folie085"></code></pre>

</div>
</div>

Note:

---

<!-- Folie 86 -->

## Objektorienterte Programmierung: <span>Konstruktoren und Kapselung</span>

<div class="cols">
<div>

- <strong>Static vs. Instance</strong>

```java
public String color;
public static String color;
```

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie086/Beispiele.java" data-region="beispiel1"></code></pre>

</div>
<div>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie086/Beispiele.java" data-region="beispiel2"></code></pre>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie086b/Beispiele.java" data-region="beispiel3"></code></pre>

</div>
</div>

Note:

---

<!-- Folie 87 -->

## Objektorienterte Programmierung: <span>Konstruktoren und Kapselung</span>

- <strong>Sichtbarkeit steuern und einschränken</strong>

| Zugriff auf | public | protected | - | private |
|---|---|---|---|---|
| Gleiche Klasse | ✅ | ✅ | ✅ | ✅ |
| Gleicher Package, andere Klasse | ✅ | ✅ | ✅ | ❌ |
| Subklasse im gleichen Package | ✅ | ✅ | ✅ | ❌ |
| Subklasse in anderem Package | ✅ | ✅ | ❌ | ❌ |
| Andere Klasse in anderem Package | ✅ | ❌ | ❌ | ❌ |


Note:

---

<!-- Folie 88 -->

## Objektorienterte Programmierung: <span>Konstruktoren und Kapselung</span>

- <strong>Sichtbarkeit steuern und einschränken</strong>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/Car.java" data-region="folie085"></code></pre>

<img src="img/0e6b6092ef.png" alt="">

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/Car.java" data-region="folie088"></code></pre>

Note:

---

<!-- Folie 89 -->

## Objektorienterte Programmierung: <span>Konstruktoren und Kapselung</span>

<div class="cols">
<div>

- <strong>Eigene Klasse erstellen</strong>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie082/Car.java" data-region="folie"></code></pre>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie082b/Car.java" data-region="folie"></code></pre>

</div>
<div>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie082c/Car.java" data-region="folie"></code></pre>

</div>
</div>

Note:

---

<!-- Folie 90 -->

## Objektorienterte Programmierung: <span>Konstruktoren und Kapselung</span>

- <strong>Eigene Klasse verwenden</strong>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie083/Main.java" data-region="folie"></code></pre>

Note:

---

<!-- Folie 91 -->

## Objektorienterte Programmierung: <span>Konstruktoren und Kapselung</span>

<div class="cols">
<div>

- <strong>Eigene Klasse verändern</strong>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie084/Car.java" data-region="member1"></code></pre>

</div>
<div>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie084/Beispiele.java" data-region="beispiel1"></code></pre>

</div>
</div>

Note:

---

<!-- Folie 92 -->

## Objektorienterte Programmierung: <span>Konstruktoren und Kapselung</span>

<div class="cols">
<div>

- <strong>Konstruktor der Klasse verändern bzw. anpassen</strong>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie085/Beispiele.java" data-region="beispiel1"></code></pre>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie085/Beispiele.java" data-region="beispiel2"></code></pre>

</div>
<div>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie085/Car.java" data-region="folie"></code></pre>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/Car.java" data-region="folie085"></code></pre>

</div>
</div>

Note:

---

<!-- Folie 93 -->

## Objektorienterte Programmierung: <span>Konstruktoren und Kapselung</span>

<div class="cols">
<div>

- <strong>Static vs. Instance</strong>

```java
public String color;
public static String color;
```

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie086/Beispiele.java" data-region="beispiel2"></code></pre>

</div>
<div>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie086/Beispiele.java" data-region="beispiel2"></code></pre>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/folien/folie086b/Beispiele.java" data-region="beispiel3"></code></pre>

</div>
</div>

Note:

---

<!-- Folie 94 -->

## Objektorienterte Programmierung: <span>Konstruktoren und Kapselung</span>

- <strong>Sichtbarkeit steuern und einschränken</strong>

| Zugriff auf | public | protected | - | private |
|---|---|---|---|---|
| Gleiche Klasse | ✅ | ✅ | ✅ | ✅ |
| Gleicher Package, andere Klasse | ✅ | ✅ | ✅ | ❌ |
| Subklasse im gleichen Package | ✅ | ✅ | ✅ | ❌ |
| Subklasse in anderem Package | ✅ | ✅ | ❌ | ❌ |
| Andere Klasse in anderem Package | ✅ | ❌ | ❌ | ❌ |


Note:

---

<!-- Folie 95 -->

## Objektorienterte Programmierung: <span>Konstruktoren und Kapselung</span>

- <strong>Sichtbarkeit steuern und einschränken</strong>

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/Car.java" data-region="folie085"></code></pre>

<img src="img/0e6b6092ef.png" alt="">

<pre><code class="language-java" data-src="../../src/hse/programmieren/block4/Car.java" data-region="folie088"></code></pre>

Note:

---

## Quellen: <span>Offizielle Java-Dokumentation</span>

<p class="subtitle">Zum Nachschlagen (Java 25)</p>

<div class="cols">
<div>

<strong>API-Doku zu diesem Block</strong>

- [ArrayList](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/ArrayList.html): Liste mit Index
- [HashSet](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/HashSet.html): Menge ohne Duplikate
- [HashMap](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/HashMap.html): Schlüssel und Wert
- [ArrayBlockingQueue](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/concurrent/ArrayBlockingQueue.html): Warteschlange
- [Iterator](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Iterator.html): Collections durchlaufen
- [Arrays](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Arrays.html): Hilfsmethoden für Arrays
- [Integer](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Integer.html): Wrapper für int

</div>
<div>

<strong>Sprache und Einstieg</strong>

- [Schleifen, break und continue](https://docs.oracle.com/javase/specs/jls/se25/html/jls-14.html) (JLS, Kapitel 14)
- [Arrays](https://docs.oracle.com/javase/specs/jls/se25/html/jls-10.html) (JLS, Kapitel 10)
- [Klassen, Konstruktoren, Sichtbarkeit](https://docs.oracle.com/javase/specs/jls/se25/html/jls-8.html) (JLS, Kapitel 8)
- [Typumwandlungen](https://docs.oracle.com/javase/specs/jls/se25/html/jls-5.html) (JLS, Kapitel 5)
- [Startseite der Java-25-API](https://docs.oracle.com/en/java/javase/25/docs/api/index.html)
- [Alle Klassen und Interfaces](https://docs.oracle.com/en/java/javase/25/docs/api/allclasses-index.html)

</div>
</div>

Note:
