<!-- .slide: class="block-title" -->

# Block 8

### Mengenoperationen und Files

Note:
Automatisch aus Programmieren-1-WKB.pptx (Folien 152–158) konvertiert.


---

<!-- Folie 152 -->

## Mengenoperationen und FILES: <span>Operationen und Sortierung</span>

- <strong>List</strong>

<img src="img/44d1206e2b.png" alt="">

<img src="img/67dfe707c7.png" alt="">

<img src="img/123be34720.png" alt="">

Note:
(Original: PPTX-Folie 152)

---

<!-- Folie 153 -->

## Mengenoperationen und FILES: <span>Operationen und Sortierung</span>

- <strong>List</strong>

<img src="img/80209f8a98.png" alt="">

Note:
(Original: PPTX-Folie 153)

---

<!-- Folie 154 -->

## Mengenoperationen und FILES: <span>Operationen und Sortierung</span>

- <strong>List</strong>
    - <strong>Übung</strong>
      - Erstelle eine Klasse Auto, welche eine Menge von Radiosendernnamen hat
      - Gib den Sender auf der Konsole aus, ob es grundsätzlich den Sender BIG FM gibt
      - Falls es den Sender gibt, gib die Position des Senders aus
      - Verwende dafür <strong>keinen</strong> Loop (egal ob for, while oder recursion)

Note:
(Original: PPTX-Folie 154)

---

<!-- Folie 155 -->

## Mengenoperationen und FILES: <span>Operationen und Sortierung</span>

- <strong>Referenzdatentypen in Referenzdatentypen</strong>
    - Ein Auto hat Radiosender, nicht nur Namen, sondern mehr als das
      - Radiosendername (BigFM)
      - Logo/Symbol
      - Frequenz (89.5 MHz/UKW)

<img src="img/eb23d0a6e2.png" alt="">

Note:
(Original: PPTX-Folie 155)

---

<!-- Folie 156 -->

## Mengenoperationen und FILES: <span>Operationen und Sortierung</span>

- <strong>Referenzdatentypen in Referenzdatentypen</strong>
    - <strong>Übung</strong>
      - Erstelle eine Klasse Auto, welche eine Menge von Radiosendern hat
      - Gib den Sender auf der Konsole aus, ob es grundsätzlich den Sender BIG FM gibt
      - Falls es den Sender gibt, gib die Frequenz des Senders aus
      - Verwende dafür <strong>keinen</strong> Loop (egal ob for, while oder recursion)
      - Vorsicht bei der Verwendung von der <strong>equals()</strong> und <strong>contains()</strong> Methode (<strong>Tipp</strong>: Referenz vs. Wert)

Note:
(Original: PPTX-Folie 156)

---

<!-- Folie 157 -->

## Mengenoperationen und FILES: <span>Operationen und Sortierung</span>

<div class="cols">
<div>

- <strong>Aus Dateien lesen und in Dateien schreiben</strong>

```java
Writer writer = new FileWriter("_write.txt");
writer.write("programmieren-1");
writer.close();
```

</div>
<div>

```java
Scanner scanner = new Scanner(new File("_read.txt"));

while (scanner.hasNextLine()) {
    System.out.println(scanner.nextLine());
}

scanner.close();
```

</div>
</div>

Note:
(Original: PPTX-Folie 157)

---

<!-- Folie 158 -->

## Mengenoperationen und FILES: <span>Operationen und Sortierung</span>

- <strong>Aus Dateien lesen und in Dateien schreiben</strong>
    - <strong>Übung</strong>
      - Erstelle eine Klasse Datei, welche eine zufällige Menge von Radiosendernamen hat
      - Lese alle Sendernamen ein und speichere die Menge
      - Sortiere diese Menge alphabetisch
      - Gib die sortierte Menge auf der Konsole aus

Note:
(Original: PPTX-Folie 158)
