<!-- .slide: class="block-title" -->

# Block 7

### Fehler und Testen

Note:
Automatisch aus Programmieren-1-WKB.pptx (Folien 145–151) konvertiert.


---

<!-- Folie 145 -->

## Fehler und Testen: <span>Fehler finden und behandeln</span>

- <strong>Offensichtliche Fehler</strong>
  - Manche Fehler sind sehr schnell erkannt, vor allem wenn die IDE(Entwicklungsumgebung) einen dabei unterstützt und die Stelle rot oder orange markiert.

```java
private String value = '1';
pirvate String value = "1;
private string value = "1;"
private String value = 1;
private String value = "1";
```

Note:
(Original: PPTX-Folie 145)

---

<!-- Folie 146 -->

## Fehler und Testen: <span>Fehler finden und behandeln</span>

- <strong>Komplexe Fehler</strong>
  - Manche Fehler erkennt man nicht so leicht oder erst zu spät. Bei der Fehleranalyse kann uns der Debugger behilflich sein.
  - Durch den Debugger ist es möglich das Programm bzw. Den Thread anzuhalten und einen Blick in den Speicher der JVM zu werfen.
    - Ein Thread ist vereinfacht ausgedrückt sowas wie ein Prozess, der von der CPU abgearbeitet wird.

Note:
(Original: PPTX-Folie 146)

---

<!-- Folie 147 -->

## Fehler und Testen: <span>Exceptions behandeln</span>

- <strong>Exceptions abfangen</strong>
  - Manchmal kann es zu unerwarteten oder auch erwarteten Fehlermeldungen führen. Diese können wir kontrolliert abfangen ohne das unser Programm beendet wird.

```java
Scanner scanner = new Scanner(System.in);

final Number number = scanner.nextInt();

System.out.println(number);
```

Note:
(Original: PPTX-Folie 147)

---

<!-- Folie 148 -->

## Fehler und Testen: <span>Exceptions behandeln</span>

```java
Scanner scanner = new Scanner(System.in);

try {
    final Number number = scanner.nextInt();
    System.out.println(number);
} catch (InputMismatchException exception) {
    System.err.println("hey, nur Zahlen erlaubt!");
}
```

Note:
(Original: PPTX-Folie 148)

---

<!-- Folie 149 -->

## Fehler und Testen: <span>Exceptions behandeln</span>

- <strong>Exceptions werfen</strong>
  - Durch Exceptions kann der Fluss unterbrochen werden, nicht nur von der Methode, sondern vom ganzen Programm.

```java
Scanner scanner = new Scanner(System.in);

final Number number = scanner.nextInt();

if (number.equals(0)) {
    System.err.println("Nimm eine positive Zahl");
}

System.out.println(number);
```

Note:
(Original: PPTX-Folie 149)

---

<!-- Folie 150 -->

## Fehler und Testen: <span>Exceptions BEHANDELN</span>

```java
Scanner scanner = new Scanner(System.in);

final Number number = scanner.nextInt();

if (number.equals(0)) {
    throw new RuntimeException("Ungültige Zahl, Programm wird gestoppt");
}

System.out.println(number);
```

Note:
(Original: PPTX-Folie 150)

---

<!-- Folie 151 -->

## Fehler und Testen: <span>Hausaufgaben</span>

```java
public static int process(int number) {
    int number2 = 0;

    while (number > 0) {
        number2 = number2 * 10 + (number % 10);
        number = number / 10;
    }

    return number2;
}

public static int process(int number1, int number2) {
    if (number1 == 0) {
        return number2;
    }
    return process(number1 / 10, number2 * 10 + number1 % 10);
}
```

- <strong>Hausis</strong>

Note:
(Original: PPTX-Folie 151)
