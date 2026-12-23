<!-- Folie 1 -->
<!-- .slide: class="title-slide" -->
# Programmieren 1 WKB

### Vorlesung 1–15

Hochschule Esslingen

---

<!-- Folie 2 -->

## Wer sind wir?

<p class="subtitle">Kurze Vorstellung</p>

<div class="cols">
<div>

- <strong>Klemens Morbe</strong>
  - Studium
    - Software Engineering (Hochschule Heilbronn)
    - Distributed Computing Systems Engineering (University London)
  - Berufserfahrung
    - Fullstack Softwareentwickler seit 2015
  - Hobbies
    - Gaming (online/offline)
    - Programmieren
    - Photographie
  - Kontakt
    - [Klemens.Morbe@hs-esslingen.de](mailto:Klemens.Morbe@hs-esslingen.de)

</div>
<div>

<img src="img/027faa4eef.png" alt="">

</div>
</div>

Note:


---

<!-- Folie 3 -->

## Wer sind wir?

<p class="subtitle">Kurze Vorstellung</p>

<div class="cols">
<div>

- <strong>Andreas Lautner</strong>
  - Studium
    - zzz
  - Berufserfahrung
    - Fullstack Softwareentwickler seit yyy
  - Hobbies
    - xxx
  - Kontakt:
    - [Andreas.Lautner@hs-esslingen.de](mailto:Andreas.Lautner@hs-esslingen.de)

</div>
<div>

<img src="img/c94b8c9209.jpg" alt="">

</div>
</div>

Note:


---

<!-- Folie 4 -->

## Wer Seid ihr?

<p class="subtitle">Kurze Vorstellung</p>

- Was habt ihr davor gemacht?
    - Wer hat schon mal studiert?
    - Wer hat Schon mal programmiert?
    - Was für Programmiersprachen kennt ihr schon (auch wenn nur den Namen)?
- Was möchtet ihr nach dem studium machen?
    - Wer will weiter programmieren?
    - Wer will in die Beratung?
    - Wer hat noch keine Ahnung?

Note:


---

<!-- Folie 5 -->

## Einführung

- Vorlesung freitags mit je 4 Vorlesungen à 45 min, Anzahl der Termine je nach Semester und Feiertagen
- Umfang der Vorlesung aus [Modulhandbuch SPO6 WKB](https://www.hs-esslingen.de/fileadmin/user_upload/hs-esslingen/Institut_fuer_Informatik/Modulhandbuch/Modulhandbuch_SPO6_WKB.pdf)
- 10ECTS ≈ 300h Arbeit 1/3 der Gesamtzeit des 1. Semesters
- Note rein aus der Vorlesung, das Labor ist nur zu bestehen
- Das Labor ist eine Pflichtveranstaltung und es herrscht Anwensenheitspflicht
- Klausur handschriftlich **90min**
- Probeklausur voraussichtlich im Dezember

Note:


---

<!-- Folie 6 -->

## Einordnung im Gesamtstudium

<img src="img/3109be8dd3.jpg" alt="">

Note:


---

<!-- Folie 7 -->

## Wichtige Hinweise

- <strong>04. Juni</strong> Probeklausur (Freitag)
- <strong>11. Juni</strong> Feedback und Wiederholung (Freitag)
- <strong>25. Juni letzte</strong> Vorlesung (Freitag)
- <strong>05. Juli</strong> bis <strong>23. Juli</strong> Prüfungszeit
- [Hochschulkalender 2027](https://www.hs-esslingen.de/fileadmin/media/Aktuelles/Semestertermine/Kalender_2027_V01.pdf)
- <strong>Bildet früh Lerngruppen</strong>
- Bereitet die Vorlesungen <strong>regelmäßig</strong>vor und nach
- Stellt bei Unwissenheit immer Fragen, schließt früh Lücken
- [https://discord.gg/KbhFhutTx](https://discord.gg/KbhFhutTx)

Note:


---

<!-- Folie 8 -->

## Modulziel

- „Die Studierenden werden in die Lage versetzt, technische Aufgabenstellungen zu verstehen, einen Algorithmus zur Lösung der Aufgabe zu entwickeln und anschließend auf Basis des Algorithmus ein Programm in einer Programmiersprache zu erstellen.“
- <strong>Beispiel</strong>
- Implementiere ein Programm, das überprüft, ob ein vom Benutzer eingegebenes Passwort bestimmten Sicherheitsanforderungen entspricht. Das Passwort muss mindestens 16 Zeichen lang sein, eine Zahl, ein Sonderzeichen aber nicht am Anfang oder Ende enthalten.

Note:


---

<!-- Folie 9 -->

## Themenübersicht

<p class="subtitle">Das werden wir behandeln</p>

- Grundlagen
- Operatoren, Verzweigungen und Schleifen
- Arrays, Collections und Schleifen
- Objektorientierte Programmierung (OOP)
- Rekursion &amp;&amp; Text Operationen
- Polymorphie
- Fehler &amp; Testen
- Mengenoperationen &amp; Enum &amp; Record &amp; Switch Expressions
- <strong>Prüfungsvorbereitung</strong> - Probe-Klausur (04.06.2027, Freitag)
- <strong>Prüfungsvorbereitung</strong> - Feedback und Wiederholung (11.06.2027, Freitag)
- Dateioperationen

Note:

---

## Quellen: <span>Offizielle Java-Dokumentation</span>

<p class="subtitle">Zum Nachschlagen (Java 25)</p>

<div class="cols">
<div>

<strong>API-Doku</strong>

- [Startseite der Java-25-API](https://docs.oracle.com/en/java/javase/25/docs/api/index.html): alle Module und Pakete
- [Alle Klassen und Interfaces](https://docs.oracle.com/en/java/javase/25/docs/api/allclasses-index.html): alphabetische Liste
- [java.lang](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/package-summary.html): Grundlagen wie String und Math
- [java.util](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/package-summary.html): Listen, Maps, Scanner
- [java.io](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/io/package-summary.html): Dateien lesen und schreiben

</div>
<div>

<strong>Weitere Einstiege</strong>

- [JDK-25-Dokumentation](https://docs.oracle.com/en/java/javase/25/): Einstieg in alle Themen
- [Hilfe zur API-Doku](https://docs.oracle.com/en/java/javase/25/docs/api/help-doc.html): So liest man die Seiten
- [Java Language Specification](https://docs.oracle.com/javase/specs/jls/se25/html/index.html): die Sprache im Detail (JLS)

</div>
</div>

Note:
