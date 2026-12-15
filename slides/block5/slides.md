<!-- .slide: class="block-title" -->

# Block 5

### Enums, Switch, Rekursion, Strings und Records

Note:
Automatisch aus Programmieren-1-WKB.pptx (Folien 96–125) konvertiert.


---

<!-- Folie 96 -->

## Progress Report - Woche 6/15

- <strong>10 ECTS → 300h</strong>
- 300h / 15 Wochen = <strong>20h/Woche</strong>
- <strong>Kontaktzeit (Vorlesung / Labor):</strong>
- 6 Wochen × 8 Vorlesungsstunden × 45 min = 36<strong>h</strong>
- <strong>Bis jetzt (Woche 6):</strong>
- 6 Wochen × 20h/Woche = 120<strong>h</strong>
- <strong>Differenz (Eigenarbeit):</strong>
- 120h – 36h = 84<strong>h</strong>
- <strong>--&gt; 2,1 reguläre vollzeit Arbeitswochen</strong>

Note:
(Original: PPTX-Folie 96)

---

<!-- Folie 97 -->

## Enums

- <strong>Enum</strong>

```java
public class Vehicle {

    public boolean engineStarted;

}
```

Note:
(Original: PPTX-Folie 97)

---

<!-- Folie 98 -->

## Enums

- <strong>Enum</strong>

<img src="img/d90751d32c.png" alt="">

Note:
(Original: PPTX-Folie 98)

---

<!-- Folie 99 -->

## Enums

- <strong>Enum</strong>

```java
public class Vehicle {

    public String ignitionLockPosition;
//  public short ignitionLockPosition;

}
```

Note:
(Original: PPTX-Folie 99)

---

<!-- Folie 100 -->

## Enums

- <strong>Enum</strong>

```java
public class Car {

    private IgnitionState ignitionState;

}
```

Note:
(Original: PPTX-Folie 100)

---

<!-- Folie 101 -->

## Enums

- <strong>Enum</strong>

```java
public enum IgnitionState {
    LOCK,
    ACC,
    ON,
    START
}
```

Note:
(Original: PPTX-Folie 101)

---

<!-- Folie 102 -->

## Switch

- Die andere Art IF

- Um Enums im Einsatz zu sehen, müssen wir noch ein Schritt zurück gehen

```java
String kundenTyp = "PREMIUM";
int rabatt;

if (kundenTyp.equals("STANDARD")) {
    rabatt = 0;
} else if (kundenTyp.equals("PREMIUM")) {
    rabatt = 10;
} else if (kundenTyp.equals("VIP")) {
    rabatt = 20;
} else {
    rabatt = 0;
}

System.out.println("Dein Rabatt: " + rabatt + "%");
```

Note:
(Original: PPTX-Folie 102)

---

<!-- Folie 103 -->

## Switch

- Die andere Art IF

```java
String kundenTyp = "PREMIUM";

int rabatt = switch (kundenTyp) {
    case "STANDARD" -> 0;
    case "PREMIUM" -> 10;
    case "VIP" -> 20;
    default -> 0;
};

System.out.println("Dein Rabatt: " + rabatt + "%");
```

Note:
(Original: PPTX-Folie 103)

---

<!-- Folie 104 -->

## Switch

- Die andere Art IF

```java
String kundenTyp = "PREMIUM";

int rabatt = switch (kundenTyp) {
    case "STANDARD" -> {
System.out.println("kein Discount");
yield 0;
    }
    case "PREMIUM" -> {
System.out.println("bissle Discount");
yield 10;
    }
    case "VIP" -> {
System.out.println("Praktiker Discount");
yield 20;
    }
    default -> {
System.out.println("kein Discount");
yield 0;
    }
};

System.out.println("Dein Rabatt: " + rabatt + "%");
```

Note:
(Original: PPTX-Folie 104)

---

<!-- Folie 105 -->

## Switch

- STANDARD vs. default

```java
String kundenTyp = "PREMIUM";

int rabatt = switch (kundenTyp) {
    case "STANDARD" -> 0;
    case "PREMIUM" -> 10;
    case "VIP" -> 20;
    default -> 0;
};

System.out.println("Dein Rabatt: " + rabatt + "%");
```

Note:
(Original: PPTX-Folie 105)

---

<!-- Folie 106 -->

## Switch

- STANDARD vs. default

```java
Type kundenTyp = Type.PREMIUM;

int rabatt = switch (kundenTyp) {
    case STANDARD -> 0;
    case PREMIUM -> 10;
    case VIP -> 20;
};

System.out.println("Dein Rabatt: " + rabatt + "%");
```

Note:
(Original: PPTX-Folie 106)

---

<!-- Folie 107 -->

## Enums

- <strong>Enum</strong>
  - <strong>Vorteile</strong>
    - Typsicherheit,
    - Lesbarkeit,
    - (Ab)zählbarkeit bzw. Endlichkeit/Kein String "Chaos"
  - <strong>Nachteile</strong>
    - Flexibilität

<img src="img/be45e17e23.png" alt="">

- https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.9

Note:
(Original: PPTX-Folie 107)

---

<!-- Folie 108 -->

## ENUMs

- <strong>Übung</strong>
    - Wandle das if-else Konstrukt in eine Switch Expression mit Enums um.

```java
public String getDisplayMessage(String carStatus) {

    if (carStatus.equals("DRIVING")) {
        return "Gute Fahrt! Odometer läuft.";
    } else if (carStatus.equals("STOPPED") || carStatus.equals("PARKED")) {
        return "Fahrzeug steht sicher.";
    } else if (carStatus.equals("REFUELING")) {
        return "Tankvorgang läuft... Bitte Motor auslassen.";
    } else {
        return "Unbekannter Systemstatus!";
    }
}
```

Note:
(Original: PPTX-Folie 108)

---

<!-- Folie 109 -->

## ENUMs

- <strong>Zurück zur Hausaufgabe vor 2 Wochen</strong>

```java
public class Car {

    private String model;
    private int buildYear;
    private String color;
    private boolean leftHandDrive;
    private boolean secondHand;
    private double odometer;
    private List<String> features;
```

Note:
(Original: PPTX-Folie 109)

---

<!-- Folie 110 -->

## ENUMs

- <strong>Übungsaufgabe (JETZT)</strong>
    - Implementiere eine Enum-Klasse, welche Kleinwagen, Limousine, SUV und Sportwagen als Werte hält.
    - Implementiere eine Klasse, die eine Funktion hat, welche Mietpreise berechnet.
      - Die Mietpreise ergeben sich, wie folgt:
        - Kleinwagen 39.99 €
        - Limousine 79.99 €
        - SUV 99.99 €
        - Sportwagen 149.99 €

Note:
(Original: PPTX-Folie 110)

---

<!-- Folie 111 -->

## Rekursion und Text Operationen: <span>Rekursion</span>

- <strong>Arbeit mit Text/String</strong>
    - String Klasse und Methoden
    - Transformationen
    - Verkettung und Aufspaltung

Note:
(Original: PPTX-Folie 111)

---

<!-- Folie 112 -->

## Rekursion und Text Operationen: <span>Rekursion</span>

- <strong>Arbeit mit Text/String</strong>
    - String Klasse und Methoden
    - Transformationen
    - Verkettung und Aufspaltung

```java
String text = "Hallo meine Freunde";
```

Note:
(Original: PPTX-Folie 112)

---

<!-- Folie 113 -->

## Rekursion und Text Operationen: <span>Rekursion</span>

<div class="cols">
<div>

- <strong>Arbeit mit Text/String</strong>

```java
text.length()
```

```java
text.charAt(0)
```

```java
text.substring(0,1)
```

```java
text.toLowerCase()
```

```java
text.toUpperCase()
```

</div>
<div>

```java
text.equals("Hi")
```

```java
text.contains("Hi")
```

```java
text.startsWith("h")
```

```java
text.indexOf("e")
```

```java
text.isEmpty()
```

</div>
</div>

Note:
(Original: PPTX-Folie 113)

---

<!-- Folie 114 -->

## Rekursion und Text Operationen: <span>Rekursion</span>

- <strong>Arbeit mit Text/String</strong>

```java
text.replace("e", "X")
```

```java
text.split(" ")
```

```java
text.repeat(10)
```

Note:
(Original: PPTX-Folie 114)

---

<!-- Folie 115 -->

## Rekursion und Text Operationen: <span>Rekursion</span>

- <strong>Rekursion in einem Satz</strong>
- Eine Funktion löst ein Problem, indem sie sich selbst auf kleinere Teilprobleme anwendet.
- <strong>Kernidee:</strong> Teile-und-Herrsche
- <strong>Drei Muss-Regeln</strong>
    - <strong>Basisfall</strong> ohne weiteren Aufruf
    - <strong>Fortschritt</strong> hin zum Basisfall
    - <strong>Alle Eingaben</strong> sind abgedeckt
- <strong>Call-Stack:</strong> Jeder Aufruf „merkt“ sich Kontext -&gt; wird nach Rückkehr fortgesetzt

Note:
(Original: PPTX-Folie 115)

---

<!-- Folie 116 -->

## Rekursion und Text Operationen: <span>Text Operationen</span>

<div class="cols">
<div>

- <strong>Rekursion im Einsatz</strong>
    - Problem wird bei jedem Aufruf „kleiner“ (n-&gt;n-1)

```java
static int pow(int a, int n) {
    if (n == 0) return 1;
    return a * pow(a, n - 1);
}
```

</div>
<div>

- <strong>Vorsicht:</strong> Kein Basisfall -&gt; Endlosschleife -&gt; Stackoverflow

</div>
</div>

Note:
(Original: PPTX-Folie 116)

---

<!-- Folie 117 -->

## Rekursion und Text Operationen: <span>Text Operationen</span>

<div class="cols">
<div>

- <strong>Rekursion vs. Iteration</strong>
- Beide ist korrekt, jedoch ist rekursiv ist oft „mathematisch“ näher dran, iterativ meist ressourcenschonender

```java
static int recursiveFactorial(int value) {
    if (value <= 1) {
        return 1;
    }
    return value * recursiveFactorial(value - 1);
}
```

</div>
<div>

```java
static int iterativeFactorial(int value) {
    int sum = 1;
    for (int i = 2; i <= value; i++) {
        sum *= i;
    }
    return sum;
}
```

</div>
</div>

Note:
(Original: PPTX-Folie 117)

---

<!-- Folie 118 -->

## Rekursion und Text Operationen: <span>Text Operationen</span>

- <strong>Rekursion vs. Iteration</strong>

| Aspekt | Rekursion | Iteration |
|---|---|---|
| Gedanke | Teile-und-Herrsche | Wiederholung per Schleife |
| Lesbarkeit | Natürlich bei hierarchischen Problemen | Klar bei linearen Abläufen |
| Leistung | Overhead pro Aufruf (langsamer) | Kein Overhead (schneller) |
| Speicher | Stack-Nutzung, Tiefe ist begrenzt | Konstant |
| Debugging | Kelle schwer nachzuverfolgen | Schritt für Schritt sehr klar |


Note:
(Original: PPTX-Folie 118)

---

<!-- Folie 119 -->

## Rekursion und Text Operationen: <span>Text Operationen</span>

- <strong>Rekursion</strong>
- <strong>+ Vorteile</strong>
    - Elegant &amp; kurz bei Baum/Hierarchie-Problemen
    - Spiegelt oft natürliche Problemstruktur
    - Gute Passform für Divide-and-Conquer
- <strong>– Nachteile</strong>
    - Stack-Overflows bei tiefer Rekursion
    - Mehr Speicher durch Aufrufstapel
    - Debugging kniffliger

Note:
(Original: PPTX-Folie 119)

---

<!-- Folie 120 -->

## Rekursion und Text Operationen: <span>Text Operationen</span>

- <strong>Iteration</strong>
- <strong>+ Vorteile</strong>
    - Weniger Speicher, schneller bei linearen Aufgaben
    - Kein Stack-Overflow-Risiko
    - Einfaches Debugging
- <strong>– Nachteile</strong>
    - Für rekursive Strukturen oft umständlicher
    - Schleifen-Fehler (off-by-one) wahrscheinlicher
    - Zustand/Indizes manuell verwalten

Note:
(Original: PPTX-Folie 120)

---

<!-- Folie 121 -->

## Rekursion und Text Operationen: <span>Text Operationen</span>

- <strong>Aufgaben</strong>
    - Erstelle ein Palindrom für ein ganzes Wort (z.B. OTTO)
    - Erstelle ein Camelcase nach jedem Buchstaben (z.B. oTtO)

Note:
(Original: PPTX-Folie 121)

---

<!-- Folie 122 -->

## IMMUTABILITY: <span>records</span>

<img src="img/f7c9adc76e.png" alt="">

Note:
(Original: PPTX-Folie 122)

---

<!-- Folie 123 -->

## IMMUTABILITY: <span>records</span>

```java
public final class ClassicCar {

    private final String model;
    private final Color color;
    private final double price;

    public ClassicCar(String model, Color color, double price) {
        this.model = model;
        this.color = color;
        this.price = price;
    }
```

Note:
(Original: PPTX-Folie 123)

---

<!-- Folie 124 -->

## IMMUTABILITY: <span>records</span>

<img src="img/55c706f86c.png" alt="">

Note:
(Original: PPTX-Folie 124)

---

<!-- Folie 125 -->

## CHEATSHEET

- <strong>QR Code</strong>

<img src="img/9a5d95a1a8.png" alt="">

Note:
(Original: PPTX-Folie 125)
