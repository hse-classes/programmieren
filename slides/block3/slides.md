<!-- .slide: class="block-title" -->

# Block 3

### Operatoren und Verzweigungen

Note:
Automatisch aus Programmieren-1-WKB.pptx (Folien 27–43) konvertiert.


---

<!-- Folie 27 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

- <strong>Arithmetische Operatoren</strong>

```java
int a = 10;
int b = 3;

int add = a + b;
int substract = a - b;
int multiply = a * b;
int divide = a / b;
int modulo = a % b;
```

Note:
(Original: PPTX-Folie 27)

---

<!-- Folie 28 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

- <strong>Arithmetische Operatoren: Addition</strong>
- Aufgabe:

```java
int carPrice = 25000;
int insurance = 800;
int registration = 150;

int totalCost = 0;
System.out.println("totalCost");
```

Note:
(Original: PPTX-Folie 28)

---

<!-- Folie 29 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

- <strong>Arithmetische Operatoren: Subtraktion</strong>
- Aufgabe:

```java
int listedPrice = 30000;
int discount = 8000;

int purchasedPrice = 0;
System.out.println("purchasedPrice");
```

Note:
(Original: PPTX-Folie 29)

---

<!-- Folie 30 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

- <strong>Arithmetische Operatoren: Multiplikation</strong>
- Aufgabe:

```java
int monthlyInsurance = 85;
int months = 12;

int yearlyInsurance = 0;
System.out.println("yearlyInsurance");
```

Note:
(Original: PPTX-Folie 30)

---

<!-- Folie 31 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

- <strong>Arithmetische Operatoren: Division</strong>
- Aufgabe:

```java
int totalFuel = 240;
int totalDistance = 3000;

int averageConsumption = 0;
System.out.println("averageConsumption");
```

Note:
(Original: PPTX-Folie 31)

---

<!-- Folie 32 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

- <strong>Arithmetische Operatoren: Punktrechnung vor Strichrechnung</strong>
- Aufgabe:

```java
int carPrice = 20000;
int insurance = 500;
int years = 3;

int totalCost = 0;
System.out.println("totalCost");
```

Note:
(Original: PPTX-Folie 32)

---

<!-- Folie 33 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

- <strong>Arithmetische Operatoren: Klammern setzen</strong>
- Aufgabe:

```java
int fuel = 60;
int toll = 15;
int people = 3;

int costPerPerson = 0;
System.out.println("costPerPerson");
```

Note:
(Original: PPTX-Folie 33)

---

<!-- Folie 34 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

<div class="cols">
<div>

- <strong>Liste von Zuweisungsoperatoren</strong>

| Operator | Bedeutung | Langform | Beispiel |
|---|---|---|---|
| = | Zuweisung | - | x = 5 |
| += | Addition und Zuweisung | x = x + y | x += 3 |
| -= | Subtraktion und Zuweisung | x = x - y | x -= 2 |
| \*= | Multiplikation und Zuweisung | x = x \* y | x \*= 4 |
| /= | Division und Zuweisung | x = x / y | x /= 2 |
| %= | Modulo und Zuweisung | x = x % y | x %= 3 |
| ++ | Inkrement | x = x + 1 | x++ oder ++x |
| -- | Dekrement | x = x - 1 | x-- oder --x |


</div>
<div>

```java
int speed = 50;
int fuel = 30;
int distance = 100;

speed = 60;
speed += 10;
fuel -= 5;
distance *= 2;
distance /= 4;
speed %= 30;

int counter = 5;
counter++;
counter--;

int a = 5;
int result1 = ++a;

int b = 5;
int result2 = b++;
```

</div>
</div>

Note:
(Original: PPTX-Folie 34)

---

<!-- Folie 35 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

- <strong>Vergleichsoperatoren</strong>

| Operator | Name | Bedeutung | Beispiel |
|---|---|---|---|
| == | Gleich | Sind beide Werte gleich? | speed == 50 |
| != | Ungleich | Sind die Werte verschieden? | fuel != 0 |
| &gt; | Größer als | Ist links größer als rechts? | age &gt; 18 |
| &lt; | Kleiner als | Ist links kleiner als rechts? | speed &lt; 130 |
| &gt;= | Größer oder gleich | Ist links ≥ rechts? | mileage &gt;= 50000 |
| &lt;= | Kleiner oder gleich | Ist links ≤ rechts? | fuel &lt;= 10 |


Note:
(Original: PPTX-Folie 35)

---

<!-- Folie 36 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

- <strong>Begriffserklärung</strong>
- <strong>Wahrheitstabelle</strong>

| Operator | Name | Bedeutung |
|---|---|---|
| &amp;&amp; | UND (AND) | Beide Bedingungen müssen erfüllt sein |
| \|\| | ODER (OR) | Mindestens eine Bedingung muss erfüllt sein |
| ! | NICHT (NOT) | Kehrt das Ergebnis um |


| A | B | A &amp;&amp; B | A \|\| B | !A | !B |
|---|---|---|---|---|---|
| true | true | true | true | false | false |
| true | false | false | true | false | true |
| false | true | false | true | true | false |
| false | false | false | false | true | true |


Note:
(Original: PPTX-Folie 36)

---

<!-- Folie 37 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

<div class="cols">
<div>

- <strong>Beispiele</strong>

```java
int currentSpeed = 50;
int speedLimit = 50;
String fuelType = "Diesel";
String requiredFuel = "Benzin";
int odometer = 50000;
int serviceInterval = 50000;
int price = 25000;
int minimumSpeed = 30;

boolean speedOk = currentSpeed == speedLimit;
boolean wrongFuel = fuelType != requiredFuel;
boolean tooFast = currentSpeed > speedLimit;
boolean tooSlow = currentSpeed < minimumSpeed;
boolean serviceNeeded = odometer >= serviceInterval;
boolean affordable = price <= 30000;
```

</div>
<div>

<img src="img/fb146653c0.png" alt="">

</div>
</div>

Note:
(Original: PPTX-Folie 37)

---

<!-- Folie 38 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

<div class="cols">
<div>

- <strong>Beispiele für Kombinationen</strong>

```java
int odometer = 50000;
int serviceInterval = 50000;

boolean hasKey = true;
boolean hasLicense = true;
boolean engineRunning = true;
boolean fuelAvailable = true;
boolean warningLight = false;
boolean isWeekend = false;

boolean canStart = hasKey && fuelAvailable;

boolean needsAttention = warningLight || isWeekend;

boolean engineOff = !engineRunning;
```

</div>
<div>

<img src="img/0355d6c2a1.png" alt="">

</div>
</div>

Note:
(Original: PPTX-Folie 38)

---

<!-- Folie 39 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

- <strong>Aufgabe</strong>
  - # muss durch etwas ersetzt werden (durch <strong>nichts</strong> oder <strong>!</strong> Oder <strong>Vergleichsoperatoren</strong>, <strong>&amp;&amp;</strong> oder <strong>\|\|</strong>)

```java
int odometer = 50000;
int serviceInterval = 50000;

boolean hasLicense = true;
boolean engineRunning = true;
boolean warningLight = false;

boolean readyToDrive = #hasLicense # #engineRunning ## #warningLight;

boolean urgentService = #odometer # #serviceInterval # #warningLight;

System.out.println("Ready to drive: " + readyToDrive);
System.out.println("Urgent service: " + urgentService);
```

Note:
(Original: PPTX-Folie 39)

---

<!-- Folie 40 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

- <strong>If-Bedingung</strong>
  - Eine if-Anweisung ist wie eine Verzweigung im Programm: <strong>Wenn das stimmt, dann mach das!</strong>

```java
if (Bedingung) {
    // Mach das hier, WENN die Bedingung stimmt
}
```

```java
if (true) {
    System.out.println("Dieser Code wird immer ausgeführt");
}
```

```java
if (false) {
    System.out.println("Dieser Code wird nie ausgeführt");
}
```

Note:
(Original: PPTX-Folie 40)

---

<!-- Folie 41 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

<div class="cols">
<div>

- <strong>If-Else-Bedingung</strong>

```java
if (false) {
    System.out.println("Dieser Code wird nie ausgeführt");
} else {
    System.out.println("Dieser Code wird ausgeführt");
}
```

```java
int speed = 45;

if (speed > 50) {
    System.out.println("Zu schnell - Strafe!");
} else if (speed > 30) {
    System.out.println("Geschwindigkeit OK");
} else {
    System.out.println("Zu langsam - Verkehrshindernis!");
}
```

</div>
<div>

```java
int speed = 60;
int speedLimit = 50;
boolean hasLicense = true;
int fuelLevel = 15;

if (speed > speedLimit) {
    System.out.println("Zu schnell gefahren!");
}

if (hasLicense) {
    System.out.println("Darf fahren");
} else {
    System.out.println("Darf nicht fahren");
}

if (fuelLevel > 10) {
    System.out.println("Genug Sprit vorhanden");
} else {
    System.out.println("Tanken erforderlich");
}

if (hasLicense && fuelLevel > 5) {
    System.out.println("Fahrt kann beginnen");
}
```

</div>
</div>

Note:
(Original: PPTX-Folie 41)

---

<!-- Folie 42 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

- <strong>If-Else-Bedingung Verschachtelung</strong>

```java
boolean hasLicense = true;
int fuelLevel = 15;

if (hasLicense) {
    if (fuelLevel > 10) {
        System.out.println("Kann fahren - alles OK");
    } else {
        System.out.println("Hat Führerschein, aber muss tanken");
    }
} else {
    if (fuelLevel > 10) {
        System.out.println("Hat Sprit, aber keinen Führerschein");
    } else {
        System.out.println("Weder Führerschein noch Sprit");
    }
}
```

Note:
(Original: PPTX-Folie 42)

---

<!-- Folie 43 -->

## Entscheidungen treffen: <span>Operatoren und Verzweigungen</span>

- <strong>Aufgabe</strong>
- Schreibe ein oder mehrere If-Bedingungen, die prüfen ob jemand angeschnallt(ja/nein) ist UND der Motor(ja/nein) an ist

Note:
(Original: PPTX-Folie 43)
