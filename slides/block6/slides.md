<!-- .slide: class="block-title" -->

# Block 6

### Polymorphie

Note:
Automatisch aus Programmieren-1-WKB.pptx (Folien 126–144) konvertiert.


---

<!-- Folie 126 -->

## Lehrevaluation

<div class="cols">
<div>

- <strong>Lehrveranstaltung</strong>: Programmieren
- <strong>Studiengang</strong>: WKB
- <strong>Hinweise</strong>
    - <strong>Start des Evaluationszeitraums:</strong> 16.11.2026
    - <strong>Ende des Evaluationszeitraums:</strong> 20.12.2026 23:59:00
    - [https://evasys.hs-esslingen.de/evasys/online.php?pswd=1UQEW](https://evasys.hs-esslingen.de/evasys/online.php?pswd=1UQEW)

</div>
<div>

<img src="img/5edd455cbe.png" alt="">

</div>
</div>

Note:
(Original: PPTX-Folie 126)

---

<!-- Folie 127 -->

## Polymorphie – Versuch 1

- <strong>Aufgaben</strong>
    - Erstellt eine Klasse CombustionCar.
      - Eigenschaften: wheels, fuelLevel, horsepower
      - Methoden:
        - drive(): returns void
        - refuel(int fuel): returns fuelLevel
        - toString(): returns &lt;Eigenschaften&gt;
    - Erstelle eine Klasse ElectricCar.
      - Eigenschaften: wheels, batteryLevel, horsepower
      - Methoden:
        - drive(): returns void
        - load(int kWh) : returns void
        - toString(): returns &lt;Eigenschaften&gt;

Note:
(Original: PPTX-Folie 127)

---

<!-- Folie 128 -->

## Polymorphie: <span>Code wiederverwenden mit „extends“</span>

- <strong>Polymorphie bzw. Extends in einem Satz – Warum?</strong>
  - Extends erlaubt, dass wir denselben Code für unterschiedliche (Fahrzeug-)Typen verwenden – das richtige Verhalten ergibt sich automatisch zur Laufzeit.
- <strong>+ Vorteile</strong>
    - Code nur einmal schreiben
    - Reduzierter Code -&gt; weniger Fehler
    - Klare Struktur
    - Grundfunktionen
    - Erweiterung und Spezialisierung
- <strong>– Nachteile</strong>
    - Starke Kopplung
    - Instabile oder falsche Hierarchiebildung e.g. "Bike extends Airplane"
    - Eingeschränkte Flexibilität
    - Bei tiefer Verschachtelung unübersichtlich und schwer nachvollziehbar

Note:
(Original: PPTX-Folie 128)

---

<!-- Folie 129 -->

## Polymorphie: <span>Step by Step</span>

- Gemeinsame Eigenschaften finden &lt;Was&gt;
- Gemeinsames Verhalten finden &lt;Wie&gt;
- Abstrakte Basis finden &lt;Abstrakte Basisklasse / Oberklasse&gt;
- extends nutzen &lt;Subklasse / Kindklasse&gt;
- super nutzen
- Overloading und Overriding

Note:
(Original: PPTX-Folie 129)

---

<!-- Folie 130 -->

## POLYMORPHIE: <span>Eigenschaften &amp; Verhalten</span>

- Gemeinsame Eigenschaften finden &lt;Was&gt;
    - wheels
    - horsepower
    - fuelLevel
    - batteryLevel
- Gemeinsames Verhalten finden &lt;Wie&gt;
    - drive()
    - toString()
    - refuel(int fuel)
    - charge(int kWh)

Note:
(Original: PPTX-Folie 130)

---

<!-- Folie 131 -->

## POLYMORPHIE: <span>Abstrakte Basisklasse</span>

<div class="cols">
<div>

```java
public class Vehicle {
    protected int wheels;
    protected int horsepower;

    public Vehicle(int wheels, int horsepower) {
        this.wheels = wheels;
        this.horsepower = horsepower;
    }

    public void drive() {
    }

    @Override
    public String toString() {
        return "wheels=" + wheels + ", horsepower=" + horsepower;
    }
}
```

</div>
<div>

<img src="img/79920582f2.jpg" alt="">

</div>
</div>

Note:
public abstract class Vehicle {
    protected int wheels;
    protected int horsepower;
 
    public Vehicle(int wheels, int horsepower) {
        this.wheels = wheels;
        this.horsepower = horsepower;
    }
 
    public void drive() {
    }
 
    @Override
    public String toString() {
        return "wheels=" + wheels + ", horsepower=" + horsepower;
    }
}

(Original: PPTX-Folie 131)

---

<!-- Folie 132 -->

## POLYMORPHIE: <span>Subclass - combustionCar</span>

<div class="cols">
<div>

```java
public class CombustionCar extends Vehicle {

    private int fuelLevel;

    public CombustionCar(int wheels, int horsepower, int fuelLevel) {
        super(wheels, horsepower);
        this.fuelLevel = fuelLevel;
    }

    public int refuel(int fuel) {
        return this.fuelLevel += fuel;
    }

    @Override
    public void drive() {
        this.fuelLevel -= 50;
        System.out.println("Vroom vroom");
    }

    @Override
    public String toString() {
        return "CombustionCar{" + super.toString() + ", fuelLevel=" + fuelLevel + "}";
    }
}
```

</div>
<div>

<img src="img/79920582f2.jpg" alt="">

</div>
</div>

Note:
public class CombustionCar extends Vehicle {
 
    private int fuelLevel;
 
    public CombustionCar(int wheels, int horsepower, int fuelLevel) {
        super(wheels, horsepower);
        this.fuelLevel = fuelLevel;
    }
 
    public int refuel(int fuel) {
        return this.fuelLevel += fuel;
    }
 
    @Override
    public void drive() {
        this.fuelLevel -= 50;
        System.out.println(“Vroom vroom”);
    }
 
    @Override
    public String toString() {
        return "CombustionCar{" + super.toString() + ", fuelLevel=" + fuelLevel + "}";
    }
}

(Original: PPTX-Folie 132)

---

<!-- Folie 133 -->

## POLYMORPHIE: <span>Subclass - Car</span>

<div class="cols">
<div>

```java
public class ElectricCar extends Vehicle {

    private int batteryLevel;

    public ElectricCar(int wheels, int horsepower, int batteryLevel) {
        super(wheels, horsepower);
        this.batteryLevel = batteryLevel;
    }

    public void charge(int kWh) {
        this.batteryLevel += kWh;
    }

    @Override
    public void drive() {
        this.batteryLevel -= 100;
        System.out.println("Whirr...");
    }

    @Override
    public String toString() {
        return "ElectricCar{" + super.toString() + ", batteryLevel=" + batteryLevel + "}";
    }
}
```

</div>
<div>

<img src="img/79920582f2.jpg" alt="">

</div>
</div>

Note:
public class ElectricCar extends Vehicle {
 
    private int batteryLevel;
 
    public ElectricCar(int wheels, int horsepower, int batteryLevel) {
        super(wheels, horsepower);
        this.batteryLevel = batteryLevel;
    }
 
    public void charge(int kWh) {
          batteryLevel += kWh;
    }
 
    @Override
    public void drive() {
          batteryLevel -= 100;
          System.out.println(“Whirr...”);
    }
 
    @Override
    public String toString() {
        return "ElectricCar{" + super.toString() + ", batteryLevel=" + batteryLevel + "}";
    }
}

(Original: PPTX-Folie 133)

---

<!-- Folie 134 -->

## Exkurs: <span>Overload vs Override</span>

<div class="cols">
<div>

- Overload
    - Gleicher Methodenname
    - Unterschiedliche Parameter
    - Passiert in derselben Klasse
    - Methode wird <strong>überladen</strong>, nicht ersetzt
    - Compilezeit-Polymorphie
- Override
    - Gleicher Methodenname
    - Gleiche Parameter
    - Neue Implementierung
    - Passiert zwischen Oberklasse und Unterklasse
    - Methode der Oberklasse wird <strong>ersetzt</strong>
    - Sollte mit @Override gekennzeichnet werden
    - Laufzeit-Polymorphie

</div>
<div>

<img src="img/e430a14615.png" alt="">

</div>
</div>

Note:
(Original: PPTX-Folie 134)

---

<!-- Folie 135 -->

## Polymorphie – Versuch 2?

- <strong>Aufgaben</strong>
    - Erstellt eine Klasse CombustionCar.
      - Eigenschaften: wheels, fuelLevel, horsepower
      - Methoden:
        - drive(): returns void
        - refuel(int fuel): returns void
        - toString(): returns &lt;Eigenschaften&gt;
    - Erstelle eine Klasse ElectricCar.
      - Eigenschaften: wheels, batteryLevel, horsepower
      - Methoden:
        - drive(): returns void
        - load(int kWh) : returns void
        - toString(): returns &lt;Eigenschaften&gt;

Note:
(Original: PPTX-Folie 135)

---

<!-- Folie 136 -->

## Polymorphie – Abstract

<div class="cols">
<div>

- <strong>Modelliert Dinge die allgemein existieren, aber nicht konkret sind</strong>
  - Methode
    - Keine Implementierung nur Signatur
    - Muss in Unterklasse überschrieben werden!
- Klasse
    - Kann abstrakte Methoden besitzen
    - Keine Instanziierung möglich
    - Gemeinsame Basis für mehrere Unterklassen
    - Enthält gemeinsame Eigenschaften/Methoden
    - Modelliert Dinge die allgemein existieren, aber nicht konkret sind

</div>
<div>

```java
public abstract class Vehicle {
    protected int wheels;
    protected int horsepower;

    public abstract void drive();
```

</div>
</div>

Note:
(Original: PPTX-Folie 136)

---

<!-- Folie 137 -->

## Polymorphie: <span>Verträge definieren mit„implements“</span>

- <strong>Polymorphie bzw. Implements in einem Satz – Warum?</strong>
- Interfaces beschreiben Fähigkeiten, die eine Klasse haben kann, ohne vorzugeben, wie sie umgesetzt werden – sie stellen eine Art von Vertrag dar an die der Programmierer halten muss.
- <strong>+ Vorteile</strong>
    - Mehr Flexibilität als Vererbung (Extends)
    - Mehrere Interfaces können implementiert werden
    - Beschreibt Fähigkeiten e.g. kann fahren, kann springen, ...
    - Ideal über mehrere Typen hinweg
    - Fördert Entkoppelung
- <strong>– Nachteile</strong>
    - Keine gemeinsame Implementierung --&gt; mehr Code
    - Lose Struktur
    - Viele Interfaces können verwirren
    - Änderungen im Interface müssen an vielen Stellen angepasst werden
    - Kein Zustand, keine Logik

Note:
(Original: PPTX-Folie 137)

---

<!-- Folie 138 -->

## Polymorphie: <span>Step by Step</span>

- Fähigkeit identifizieren e.g. Chargeable, Refuelable, Serviceable
- Interface definieren "interface Chargeable { void charge(int kWh); }"
- Passende Klassen auswählen e.g. ElectricCar, ElectricScooter
- Interface hinzufügen "class ElectricCar extends Vehicle implements Chargeable { ... }"
- Methoden implementieren Konkretes Verhalten der Interface-Methoden in jeder Klasse ausprogrammieren.

Note:
(Original: PPTX-Folie 138)

---

<!-- Folie 139 -->

## Polymorphie: <span>Structure</span>

```java
public interface Chargeable {

    void charge(int kWh);

    void startCharging();

    void stopCharging();

    boolean isCharging();

    int getBatteryLevel();

    int getRemainingChargeTime();
```

Note:
(Original: PPTX-Folie 139)

---

<!-- Folie 140 -->

## Polymorphie: <span>Nutzen in COLLECTIONS</span>

<div class="cols">
<div>

```java
List<Vehicle> vehicles = Arrays.asList(new ElectricCar(), new CombustionCar());
```

```java
Set<Vehicle> vehicles = new HashSet<>();
vehicles.add(new ElectricCar());
vehicles.add(new CombustionCar());
```

```java
Map<String, Chargeable> vehicles = new HashMap<>();
vehicles.put("green car 1", new ElectricCar());
vehicles.put("scooter 1", new ElectricScooter());
```

</div>
<div>

```java
Set<Chargeable> vehicles = new HashSet<>();
vehicles.add(new ElectricCar());
vehicles.add(new ElectricScooter());
```

</div>
</div>

Note:
(Original: PPTX-Folie 140)

---

<!-- Folie 141 -->

## Polymorphie: <span>extends und implements &gt; Aufgabe</span>

- <strong>Definiere folgende Klassen</strong>
    - Vehicle
      - BMW(petrol), VW(electric), Audi(hybrid)
- <strong>Definiere für die Klassen folgende Fähigkeiten</strong>
    - <strong>drive()</strong> (Abstrakte Klasse Vehicle)
    - <strong>brake()</strong> (Abstrakte Klasse Vehicle)
    - <strong>add()</strong> und <strong>consume()</strong> (Interfaces um Energy/Treibstoff Level zu regulieren)
- <strong>Definiere für die Klassen folgende Eigenschaften</strong>
    - EngineType
      - Electric, Petrol, Hybrid
- <strong>Implementiere folgendes Verhalten</strong>
    - Wenn das Vehicle fährt (<strong>drive</strong>), dann wird <strong>Energie</strong>/<strong>Treibstoff</strong> um 10 reduziert. Und das <strong>tempo</strong> um 20 erhöht.
    - Wenn das Vehicle bremst (<strong>brake</strong>), dann wird <strong>Energie</strong> um 1 erhöht. Und das <strong>tempo</strong> um 20 reduziert.
    - Wenn das Fahrzeug elektrisch ist, sollte nur Energie abgezogen/hinzugefügt werden können
    - Wenn das Fahrzeug ein Verbrenner ist, dasselbe mit Treibstoff
    - Wenn das Fahrzeug beides hat, dann beides abziehen/hinzufügen möglich

Note:
(Original: PPTX-Folie 141)

---

<!-- Folie 142 -->

## Polymorphie: <span>Casting und instance of</span>

<img src="img/613c7a1f4c.png" alt="">

Note:
(Original: PPTX-Folie 142)

---

<!-- Folie 143 -->

## Polymorphie: <span>Casting und instance of</span>

```java
List<Object> objects = new ArrayList<>();
objects.add("Hello");
objects.add(123);

for (final Object o : objects) {
    if (o instanceof String s) {
        System.out.println(s);
    } else if (o instanceof Integer i) {
        System.out.println(i);
    }
}
```

Note:
(Original: PPTX-Folie 143)

---

<!-- Folie 144 -->

## Polymorphie: <span>Casting und instance of</span>

<div class="cols">
<div>

```java
static class FastCar extends Car {

    @Override
    public String toString() {
        return "FastCar";
    }

}

static class SlowCar extends Car {

    @Override
    public String toString() {
        return "SlowCar";
    }

}

static class Car {

}
```

</div>
<div>

<img src="img/f7f46211af.png" alt="">

</div>
</div>

Note:
(Original: PPTX-Folie 144)
