<!-- .slide: class="block-title" -->

# Block 4

### Schleifen, Collections und Klassen

Note:
Automatisch aus Programmieren-1-WKB.pptx (Folien 44–95) konvertiert.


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
(Original: PPTX-Folie 44)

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

```java
for (int i = 1; i <= 5; i++) {
    System.out.println("Runde " + i);
}
```

</div>
<div>

<img src="img/0dee6106b9.png" alt="">

</div>
</div>

Note:
(Original: PPTX-Folie 45)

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
(Original: PPTX-Folie 46)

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

```java
int i = 1;
while (i <= 5) {
    System.out.println("Runde " + i);
    i++;
}
```

</div>
<div>

```java
int fuel = 15;
int maxTank = 50;

System.out.println("Tanken startet bei " + fuel + "L");

while (fuel < maxTank) {
    fuel += 5;
    System.out.println("Tank: " + fuel + "L");
}

System.out.println("Tank voll!");
```

<img src="img/cd509fe9a8.png" alt="">

<img src="img/0dee6106b9.png" alt="">

</div>
</div>

Note:
(Original: PPTX-Folie 47)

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

```java
for (int i = 1; i <= 10; i++) {
    System.out.println("Hup-hup " + i);
}
```

```java
boolean engineWarm = false;
int temperature = 20;

while (!engineWarm) {
    temperature += 10;
    System.out.println("Motor: " + temperature + "°C");

    if (temperature >= 90) {
        engineWarm = true;
    }
}
```

</div>
</div>

Note:
(Original: PPTX-Folie 48)

---

<!-- Folie 49 -->

## Wiederholungen programmieren: <span>Schleifen</span>

<div class="cols">
<div>

- <strong>Do-While-Schleifen</strong>
  - Perfekt für Situationen, wo etwas MINDESTENS EINMAL passieren muss, wie ein Menü anzeigen oder nach einem Passwort fragen

</div>
<div>

```java
int choice;

do {
    System.out.println("=== FAHRZEUG MENU ===");
    System.out.println("1. Motor starten");
    System.out.println("2. Tanken");
    System.out.println("3. Beenden");
    System.out.print("Wähle: ");

    choice = new Scanner(System.in).nextInt();
    System.out.println(choice);

} while (choice != 3);

System.out.println("Programm beendet");
```

</div>
</div>

Note:
(Original: PPTX-Folie 49)

---

<!-- Folie 50 -->

## Wiederholungen programmieren: <span>Schleifen</span>

<div class="cols">
<div>

- <strong>Aufgabe</strong>
  - Ein Auto hat einen Kilometerstand von 47.500 km. Das nächste Service-Intervall ist bei 50.000 km. Das Auto fährt jeden Tag 150 km.
    - Schreib eine Schleife, die bei erforderlichem Service, das auf die Konsole ausgibt.

```java
int currentMileage = 47500;
int serviceInterval = 50000;
int dailyDistance = 150;
int day = 1;
```

</div>
<div>

<img src="img/5d915cffe5.png" alt="">

</div>
</div>

Note:
(Original: PPTX-Folie 50)

---

<!-- Folie 51 -->

## Wiederholungen programmieren: <span>Schleifen</span>

<div class="cols">
<div>

- <strong>Break</strong>
  - Schleife wird sofort verlassen

```java
System.out.println("Suche Parkplatz...");

for (int spot = 1; spot <= 20; spot++) {
    System.out.println("Prüfe Parkplatz " + spot);

    int random = (new Random().nextInt(4)) + 1;
    if (random == 1) {
        System.out.println("Parkplatz " + spot + " ist frei!");
        break;
    }
    System.out.println("Parkplatz " + spot + " belegt");
}
System.out.println("Parkplatzsuche beendet");
```

</div>
<div>

```java
System.out.println("Suche Parkplatz...");

int spot = 1;
while (spot <= 20) {
    System.out.println("Prüfe Parkplatz " + spot);

    int random = (new Random().nextInt(4)) + 1;
    if (random == 1) {
        System.out.println("Parkplatz " + spot + " ist frei!");
        break;
    }
    System.out.println("Parkplatz " + spot + " belegt");
    spot++;
}
System.out.println("Parkplatzsuche beendet");
```

</div>
</div>

Note:
(Original: PPTX-Folie 51)

---

<!-- Folie 52 -->

## Wiederholungen programmieren: <span>Schleifen</span>

- <strong>Continue</strong>
  - Schleife macht mit der nächsten Iteration weiter

```java
System.out.println("Reifendruckkontrolle:");

for (int tire = 1; tire <= 4; tire++) {
    System.out.println("Prüfe Reifen " + tire);

    int pressure = (new Random().nextInt(10)) + 15;
    System.out.println("Druck: " + pressure + " bar");

    if (pressure >= 20) {
        System.out.println("Reifen " + tire + " OK");
        continue;
    }

    System.out.println("WARNUNG: Reifen " + tire + " zu wenig Druck!");
    System.out.println("Reifen " + tire + " muss aufgepumpt werden");
}
System.out.println("Reifenkontrolle beendet");
```

Note:
(Original: PPTX-Folie 52)

---

<!-- Folie 53 -->

## Wiederholungen programmieren: <span>Schleifen</span>

- <strong>Aufgabe</strong>
  - Bau die <strong>For-Schleife</strong> in eine <strong>While-Schleife</strong> um und behalte <strong>continue</strong>

```java
System.out.println("Reifendruckkontrolle:");

for (int tire = 1; tire <= 4; tire++) {
    System.out.println("Prüfe Reifen " + tire);

    int pressure = (new Random().nextInt(10)) + 15;
    System.out.println("Druck: " + pressure + " bar");

    if (pressure >= 20) {
        System.out.println("Reifen " + tire + " OK");
        continue;
    }

    System.out.println("WARNUNG: Reifen " + tire + " zu wenig Druck!");
    System.out.println("Reifen " + tire + " muss aufgepumpt werden");
}
System.out.println("Reifenkontrolle beendet");
```

Note:
(Original: PPTX-Folie 53)

---

<!-- Folie 54 -->

## Wiederholungen programmieren: <span>Schleifen</span>

- <strong>Schleifen analysieren</strong>
  - Dank Debugging kannst du systematisch deines laufendes Programm untersuchen, um Fehler zu finden und zu verstehen, was Schritt für Schritt passiert.

<img src="img/6c6308baef.gif" alt="">

Note:
(Original: PPTX-Folie 54)

---

<!-- Folie 55 -->

## Datensammlungen: <span>Arrays und Collections</span>

<div class="cols">
<div>

- <strong>Arrays</strong>
  - Ein Array ist eine endliche Menge an Werten, z.B. nummerierte Parkplätze in einem Parkhaus

<img src="img/41d4b48be5.png" alt="">

```java
String[] carBrands;
int[] speeds;
boolean[] engineStatus;
```

</div>
<div>

```java
public static void main(String[] args) {
```

```java
String[] carBrands = new String[5];
int[] speeds = new int[3];
boolean[] engineStatus = new boolean[4];
```

</div>
</div>

Note:
(Original: PPTX-Folie 55)

---

<!-- Folie 56 -->

## Datensammlungen: <span>Arrays und Collections</span>

- <strong>Arrays befüllen</strong>

```java
String[] carBrands = new String[5];

carBrands[0] = "BMW";
carBrands[1] = "Audi";
carBrands[2] = "Mercedes";
carBrands[3] = "VW";
carBrands[4] = "Opel";
```

```java
String[] carBrands = {"BMW", "Audi", "Mercedes", "VW", "Opel"};
```

Note:
(Original: PPTX-Folie 56)

---

<!-- Folie 57 -->

## Datensammlungen: <span>Arrays und Collections</span>

- <strong>Mit Arrays arbeiten</strong>

```java
String[] carBrands = {"BMW", "Audi", "Mercedes", "VW", "Opel"};

int arrayLength = carBrands.length;
System.out.println("Anzahl Autos: " + arrayLength);
```

```java
String[] carBrands = {"BMW", "Audi", "Mercedes", "VW", "Opel"};

carBrands[1] = "Tesla";

System.out.println(carBrands[1]);
```

Note:
(Original: PPTX-Folie 57)

---

<!-- Folie 58 -->

## Datensammlungen: <span>Arrays und Collections</span>

- <strong>ArrayList</strong>
  - Eine Liste ist wie ein <strong>Array</strong>, aber flexibel, sie kann wachsen und schrumpfen

```java
ArrayList<Integer> carBrands = new ArrayList<>();
```

```java
ArrayList<String> carBrands = new ArrayList<>();

carBrands.add("BMW");
carBrands.add("Audi");
carBrands.add("Mercedes");
carBrands.add("VW");
```

Note:
(Original: PPTX-Folie 58)

---

<!-- Folie 59 -->

## Datensammlungen: <span>Arrays und Collections</span>

<div class="cols">
<div>

- <strong>Mit ArrayLists arbeiten</strong>

```java
ArrayList<String> carBrands = new ArrayList<>();

carBrands.add("BMW");
carBrands.add("Audi");
carBrands.add("Mercedes");
carBrands.add("VW");

String firstCar = carBrands.getFirst();
String secondCar = carBrands.get(1);
String lastCar = carBrands.getLast();

System.out.println("Erstes Auto: " + firstCar);
System.out.println("Zweites Auto: " + secondCar);
System.out.println("Letztes Auto: " + lastCar);
```

</div>
<div>

```java
ArrayList<String> carBrands = new ArrayList<>();

carBrands.add("BMW");
carBrands.add("Audi");
carBrands.add("Mercedes");
carBrands.add("VW");

carBrands.set(1, "Tesla");

carBrands.remove("Mercedes");
carBrands.removeFirst();

System.out.println(carBrands);
```

</div>
</div>

Note:
(Original: PPTX-Folie 59)

---

<!-- Folie 60 -->

## Datensammlungen: <span>Arrays und Collections</span>

<div class="cols">
<div>

- <strong>HashSet</strong>
  - Ein <strong>HashSet</strong> ist wie eine <strong>ArrayList</strong>, aber mit zwei wichtigen Unterschieden: Es kann nur einzigartige Elemente haben und die Reihenfolge ist nicht vorhersagbar
    - <strong>Vorsicht</strong>: Kein direkter Zugriff auf Elemente vom HashSet, warum das so ist, und wie man trotzdem an die Daten kommt, erfahren wir später.

```java
HashSet<String> carBrands = new HashSet<>();
```

</div>
<div>

```java
HashSet<String> carBrands = new HashSet<>();

carBrands.add("BMW");
carBrands.add("Audi");
carBrands.add("Mercedes");
carBrands.add("BMW");
```

</div>
</div>

Note:
(Original: PPTX-Folie 60)

---

<!-- Folie 61 -->

## Datensammlungen: <span>Arrays und Collections</span>

- <strong>ArrayBlockingQueue (Queue)</strong>
  - Eine <strong>Queue</strong> ist wie eine Warteschlange - das erste Element, das hineinkommt, kommt auch als erstes wieder heraus (FIFO - First In, First Out).

```java
ArrayBlockingQueue<String> carQueue = new ArrayBlockingQueue<>(100);
```

```java
ArrayBlockingQueue<String> carQueue = new ArrayBlockingQueue<>(100);

carQueue.add("BMW");
carQueue.add("Audi");
carQueue.add("Mercedes");
carQueue.add("VW");

String bmwOrException = carQueue.element(); // Erstes Element anschauen, Exception wenn leer
String bmwOrNull = carQueue.peek(); // Erstes Element anschauen, null wenn leer
String alsoBmwOrException = carQueue.remove(); // Erstes Element entfernen, Exception wenn leer
String audiOrNull = carQueue.poll(); // Erstes Element entfernen, null wenn leer

System.out.println(bmwOrException);
System.out.println(bmwOrNull);
System.out.println(alsoBmwOrException);
System.out.println(audiOrNull);
```

Note:
(Original: PPTX-Folie 61)

---

<!-- Folie 62 -->

## Datensammlungen: <span>Arrays und Collections</span>

- <strong>Arbeit mit ArrayBlockingQueue</strong>
  - Was bedeutet die 4 im Konstruktor?
    - Es kommt drauf an!

```java
ArrayBlockingQueue<String> carQueue = new ArrayBlockingQueue<>(4);

carQueue.add("BMW");
carQueue.add("Audi");
carQueue.add("Mercedes");
carQueue.add("VW");

carQueue.add("Porsche");
carQueue.put("Porsche");
carQueue.offer("Porsche");
```

Note:
(Original: PPTX-Folie 62)

---

<!-- Folie 63 -->

## Datensammlungen: <span>Arrays und Collections</span>

- <strong>HashMap</strong>
  - Eine HashMap ist wie ein Telefonbuch: du suchst nach einem einzigartigen Namen (Key) und bekommst die Telefonnummer (Value) zurück (Reihenfolge ist nicht garantiert)

```java
HashMap<String, String> carOwners = new HashMap<>();
```

```java
HashMap<String, String> carOwners = new HashMap<>();

carOwners.put("B-MW-123", "Max Mustermann");
carOwners.put("A-UD-456", "Anna Schmidt");
carOwners.put("M-ER-789", "Tom Weber");

System.out.println(carOwners);
```

Note:
(Original: PPTX-Folie 63)

---

<!-- Folie 64 -->

## Datensammlungen: <span>Arrays und Collections</span>

<div class="cols">
<div>

- <strong>Arbeit mit HashMap</strong>

```java
HashMap<String, String> carOwners = new HashMap<>();

carOwners.put("B-MW-123", "Max Mustermann");
carOwners.put("A-UD-456", "Anna Schmidt");
carOwners.put("M-ER-789", "Tom Weber");

String owner = carOwners.get("B-MW-123");
String unknown = carOwners.get("X-XX-999");

System.out.println("Besitzer von B-MW-123: " + owner);
System.out.println("Besitzer von X-XX-999: " + unknown);

boolean exists = carOwners.containsKey("A-UD-456");
boolean hasOwner = carOwners.containsValue("Tom Weber");
String removed = carOwners.remove("M-ER-789");

System.out.println("Entfernt: " + removed);
System.out.println("Nach Entfernung: " + carOwners);
```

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
(Original: PPTX-Folie 64)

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

```java
for (int i = 1; i <= 5; i++) {
    System.out.println("Runde " + i);
}
```

</div>
<div>

<img src="img/0dee6106b9.png" alt="">

</div>
</div>

Note:
(Original: PPTX-Folie 65)

---

<!-- Folie 66 -->

## Collections durchlaufen: <span>Iteration und Iterator</span>

<div class="cols">
<div>

- <strong>For-Schleifen</strong>
  - Eine Schleife ist wie ein Befehl an das Programm<strong>: Mach das X-mal!</strong> oder <strong>Mach das, bis eine Bedingung erfüllt ist.</strong>

```java
for (int i = 1; i <= 5; i++) {
    System.out.println("Runde " + i);
}
```

</div>
<div>

```java
String[] cars = {"BMW", "Audi", "Mercedes", "VW"};

for (int i = 0; i < cars.length; i++) {
    System.out.println("Auto " + (i+1) + ": " + cars[i]);
}
```

</div>
</div>

Note:
(Original: PPTX-Folie 66)

---

<!-- Folie 67 -->

## Collections durchlaufen: <span>Iteration und Iterator</span>

- <strong>For-Schleifen</strong>

```java
ArrayList<String> cars = new ArrayList<>();
cars.add("BMW");
cars.add("Audi");
cars.add("Mercedes");
cars.add("VW");
```

<img class="diagram" src="img/folie067-diagramm.png" alt="Diagramm Folie 67">

```java
for (int i = 0; i < cars.size(); i++) {
    System.out.println("Auto : " + cars.get(i));
}
```

```java
for (String car : cars) {
    System.out.println("Auto : " + car);
}
```

```java
Iterator<String> it = cars.iterator();
while (it.hasNext()) {
    String car = it.next();
    System.out.println("Auto : " + car);
}
```

Note:
(Original: PPTX-Folie 67)

---

<!-- Folie 68 -->

## Collections durchlaufen: <span>Iteration und Iterator</span>

- <strong>For-Schleifen</strong>

```java
for (<Typ> <ElementVar> : <Collection>) { … }
```

```java
String[] carArray = {"BMW", "Audi", "Mercedes", "VW"};
for (String car : carArray) {
    System.out.println("Auto: " + car);
}
```

```java
ArrayList<String> carList = new ArrayList<>(Arrays.asList("BMW", "Audi", "Mercedes", "VW"));
for (String car : carList) {
    System.out.println("Auto: " + car);
}
```

```java
HashSet<String> carSet = new HashSet<>(Arrays.asList("BMW", "Audi", "Mercedes", "VW"));
for (String car : carSet) {
    System.out.println("Auto: " + car);
}
```

```java
HashMap<String,Integer> carPrices = new HashMap<>();
carPrices.put("BMW", 45000);
carPrices.put("Audi",42000);
carPrices.put("Mercedes", 55000);
carPrices.put("VW",25000);
for (Map.Entry<String,Integer> entry : carPrices.entrySet()) {
    System.out.println("Auto: " + entry.getKey() + ", Preis: " + entry.getValue());
}
```

Note:
(Original: PPTX-Folie 68)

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
(Original: PPTX-Folie 69)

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
(Original: PPTX-Folie 70)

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
(Original: PPTX-Folie 71)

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
(Original: PPTX-Folie 72)

---

<!-- Folie 73 -->

## Objektorienterte Programmierung: <span>Klassen und Objekte</span>

<div class="cols">
<div>

- <strong>Primitive Datentypen</strong>
  - Promotion

</div>
<div>

```java
byte byte1 = 1;
byte byte2 = 1;

int b = (byte1+byte2);
System.out.println(b);
```

</div>
</div>

Note:
(Original: PPTX-Folie 73)

---

<!-- Folie 74 -->

## Objektorienterte Programmierung: <span>Klassen und Objekte</span>

- <strong>Primitive Datentypen</strong>
  - Narrowing

```java
double d = 9.7;
int i = (int) d; // 9 (Bruch abgeschnitten)
System.out.println(i);
```

Note:
(Original: PPTX-Folie 74)

---

<!-- Folie 75 -->

## Objektorienterte Programmierung: <span>Klassen und Objekte</span>

<div class="cols">
<div>

- <strong>Primitive Datentypen</strong>
  - Type Conversion

```java
double d = 5; // 5 → 5.0
System.out.println(d);
```

</div>
<div>

```java
int a = 5;
String s = "Auto";
System.out.println(a + s); // "5Auto"
System.out.println(s + a); // "Auto5"
```

</div>
</div>

Note:
(Original: PPTX-Folie 75)

---

<!-- Folie 76 -->

## Objektorienterte Programmierung: <span>Klassen und Objekte</span>

<div class="cols">
<div>

- <strong>Primitive Datentypen</strong>
  - Vorsicht!

```java
int x = Integer.MAX_VALUE;
int y = x + 1; // Überlauf ⇒ Integer.MIN_VALUE
System.out.println(y == Integer.MIN_VALUE);
```

</div>
<div>

```java
int x = 3;
int y = 2;
System.out.println(x / y); // 1 (Ganzzahl)
System.out.println(y / x); // 0 (Ganzzahl)
System.out.println(y / (double) x); // 1.5 (Fließkommazahl)
```

</div>
</div>

Note:
(Original: PPTX-Folie 76)

---

<!-- Folie 77 -->

## Objektorienterte Programmierung: <span>Klassen und Objekte</span>

- <strong>Primitive Datentypen</strong>
  - Autoboxing / Unboxing

```java
Integer boxed = 42;     // Autoboxing von int → Integer
int primitive = boxed;  // Unboxing von Integer → int
```

Note:
(Original: PPTX-Folie 77)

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
(Original: PPTX-Folie 78)

---

<!-- Folie 79 -->

## Objektorienterte Programmierung: <span>Klassen und Objekte</span>

- <strong>Referenz Datentypen und Primitive Datentypen</strong>
    - Primitive Datentypen speichern ihren Wert direkt auf dem Stack
    - Referenzdatentypen halten nur die Adresse, der Wert liegt im Heap
    - Primitive Datentypen haben einen Default als Feld, lokale Variablen haben keinen (Compile Error beim Bauen der Klasse)
    - Referenzdatentypen, egal wo sie sind, haben immer einen Default von null. (NullPointerException beim Zugriff auf die Instanz)
    - Primitive Datentypen: == verlgiecht Werte
    - Referenzdatentypen: == vergleicht Adressen, equals() vergleicht Inhalt

Note:
(Original: PPTX-Folie 79)

---

<!-- Folie 80 -->

## Objektorienterte Programmierung: <span>Konstruktoren und Kapselung</span>

- <strong>Referenz Datentyp am Beispiel von Integer</strong>

- "The Integer class wraps a value of the primitive type int in an object. An object of type Integer contains a single field whose type is int. In addition, this class provides several methods for converting an int to a String and a String to an int, as well as other constants and methods useful when dealing with an int."

<img src="img/e6173a33a4.png" alt="">

<img src="img/45552bf304.png" alt="">

Note:
(Original: PPTX-Folie 80)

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
(Original: PPTX-Folie 81)

---

<!-- Folie 82 -->

## Objektorienterte Programmierung: <span>Konstruktoren und Kapselung</span>

<div class="cols">
<div>

- <strong>Eigene Klasse erstellen</strong>

```java
package hse.programmieren;

public class Car {
}
```

```java
public class Car {

    public String brand;
    public String model;
    public int price;

}
```

</div>
<div>

```java
public class Car {

    public String brand;
    public String model;
    public int price;

    public void drive() {

    }

    public void steer() {

    }

    public void stop() {

    }

}
```

</div>
</div>

Note:
(Original: PPTX-Folie 82)

---

<!-- Folie 83 -->

## Objektorienterte Programmierung: <span>Konstruktoren und Kapselung</span>

- <strong>Eigene Klasse verwenden</strong>

```java
package hse.programmieren;

public class Main {

    static void main() {
        Car car = new Car();

        car.drive();
        car.stop();

        System.out.println(car.speed);
    }
}
```

Note:
(Original: PPTX-Folie 83)

---

<!-- Folie 84 -->

## Objektorienterte Programmierung: <span>Konstruktoren und Kapselung</span>

<div class="cols">
<div>

- <strong>Eigene Klasse verändern</strong>

```java
public double speed;

public void drive() {
    speed = 50;
}

public void stop() {
    speed = 0;
}
```

</div>
<div>

```java
Car car = new Car();

car.drive();

System.out.println(car.speed);

car.stop();

System.out.println(car.speed);
```

</div>
</div>

Note:
(Original: PPTX-Folie 84)

---

<!-- Folie 85 -->

## Objektorienterte Programmierung: <span>Konstruktoren und Kapselung</span>

<div class="cols">
<div>

- <strong>Konstruktor der Klasse verändern bzw. anpassen</strong>

```java
Car car = new Car();
```

```java
Car car = new Car("VW");
```

</div>
<div>

```java
public Car() {

}
```

```java
public Car(String brand) {
    this.brand = brand;
}
```

</div>
</div>

Note:
(Original: PPTX-Folie 85)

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

```java
Car car1 = new Car("VW");
car1.color = "red";
Car car2 = new Car("BMW");
car2.color = "green";

System.out.println(car1.color);
System.out.println(car2.color);
```

</div>
<div>

```java
Car car1 = new Car("VW");
car1.color = "red";
Car car2 = new Car("BMW");
car2.color = "green";

System.out.println(car1.color);
System.out.println(car2.color);
```

```java
Car car1 = new Car("VW");
Car.color = "red";
Car car2 = new Car("BMW");
Car.color = "green";

System.out.println(Car.color);
System.out.println(Car.color);
```

</div>
</div>

Note:
(Original: PPTX-Folie 86)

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
(Original: PPTX-Folie 87)

---

<!-- Folie 88 -->

## Objektorienterte Programmierung: <span>Konstruktoren und Kapselung</span>

- <strong>Sichtbarkeit steuern und einschränken</strong>

```java
public Car(String brand) {
    this.brand = brand;
}
```

<img src="img/0e6b6092ef.png" alt="">

```java
public String getBrand() {
    return this.brand;
}
```

Note:
(Original: PPTX-Folie 88)

---

<!-- Folie 89 -->

## Objektorienterte Programmierung: <span>Konstruktoren und Kapselung</span>

<div class="cols">
<div>

- <strong>Eigene Klasse erstellen</strong>

```java
package hse.programmieren;

public class Car {
}
```

```java
public class Car {

    public String brand;
    public String model;
    public int price;

}
```

</div>
<div>

```java
public class Car {

    public String brand;
    public String model;
    public int price;

    public void drive() {

    }

    public void steer() {

    }

    public void stop() {

    }

}
```

</div>
</div>

Note:
(Original: PPTX-Folie 89)

---

<!-- Folie 90 -->

## Objektorienterte Programmierung: <span>Konstruktoren und Kapselung</span>

- <strong>Eigene Klasse verwenden</strong>

```java
package hse.programmieren;

public class Main {

    static void main() {
        Car car = new Car();

        car.drive();
        car.stop();

        System.out.println(car.speed);
    }
}
```

Note:
(Original: PPTX-Folie 90)

---

<!-- Folie 91 -->

## Objektorienterte Programmierung: <span>Konstruktoren und Kapselung</span>

<div class="cols">
<div>

- <strong>Eigene Klasse verändern</strong>

```java
public double speed;

public void drive() {
    speed = 50;
}

public void stop() {
    speed = 0;
}
```

</div>
<div>

```java
Car car = new Car();

car.drive();

System.out.println(car.speed);

car.stop();

System.out.println(car.speed);
```

</div>
</div>

Note:
(Original: PPTX-Folie 91)

---

<!-- Folie 92 -->

## Objektorienterte Programmierung: <span>Konstruktoren und Kapselung</span>

<div class="cols">
<div>

- <strong>Konstruktor der Klasse verändern bzw. anpassen</strong>

```java
Car car = new Car();
```

```java
Car car = new Car("VW");
```

</div>
<div>

```java
public Car() {

}
```

```java
public Car(String brand) {
    this.brand = brand;
}
```

</div>
</div>

Note:
(Original: PPTX-Folie 92)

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

```java
Car car1 = new Car("VW");
car1.color = "red";
Car car2 = new Car("BMW");
car2.color = "green";

System.out.println(car1.color);
System.out.println(car2.color);
```

</div>
<div>

```java
Car car1 = new Car("VW");
car1.color = "red";
Car car2 = new Car("BMW");
car2.color = "green";

System.out.println(car1.color);
System.out.println(car2.color);
```

```java
Car car1 = new Car("VW");
Car.color = "red";
Car car2 = new Car("BMW");
Car.color = "green";

System.out.println(Car.color);
System.out.println(Car.color);
```

</div>
</div>

Note:
(Original: PPTX-Folie 93)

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
(Original: PPTX-Folie 94)

---

<!-- Folie 95 -->

## Objektorienterte Programmierung: <span>Konstruktoren und Kapselung</span>

- <strong>Sichtbarkeit steuern und einschränken</strong>

```java
public Car(String brand) {
    this.brand = brand;
}
```

<img src="img/0e6b6092ef.png" alt="">

```java
public String getBrand() {
    return this.brand;
}
```

Note:
(Original: PPTX-Folie 95)
