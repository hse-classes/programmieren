## Drei Arten von Fehlern
| Art | Wann | Beispiel |
|---|---|---|
| Compilerfehler | vor dem Start | `;` fehlt, falscher Typ |
| Laufzeitfehler | beim Ausführen | Exception, Programm bricht ab |
| Logikfehler | gar keine Meldung | falsches Ergebnis |

## Exceptions abfangen
<pre><code class="language-java" data-src="../../src/hse/programmieren/block7/cheatsheet/CheatSheet.java" data-region="abfangen"></code></pre>

- `try`: Code, der scheitern kann
- `catch`: läuft nur beim passenden Fehler
- `finally`: läuft immer (optional)
- Speziellere Exceptions **vor** allgemeineren fangen

> Nie leer lassen: `catch (Exception e) { }` versteckt den Fehler.

## Exceptions werfen
<pre><code class="language-java" data-src="../../src/hse/programmieren/block7/cheatsheet/CheatSheet.java" data-region="werfen"></code></pre>

`throw` beendet die Methode sofort. Fängt niemand die Exception, endet das Programm.

## Weitergeben mit throws
<pre><code class="language-java" data-src="../../src/hse/programmieren/block7/cheatsheet/CheatSheet.java" data-region="throws"></code></pre>

| | Checked | Unchecked |
|---|---|---|
| Oberklasse | `Exception` | `RuntimeException` |
| Behandeln | **Pflicht:** `catch` oder `throws` | freiwillig |
| Ursache | oft von außen (Datei fehlt) | oft Programmierfehler |
| Beispiel | `IOException` | `NullPointerException` |

## Häufige Exceptions
| Exception | Ursache |
|---|---|
| `NullPointerException` | Zugriff auf `null` |
| `ArrayIndexOutOfBounds-Exception` | Array-Index zu groß oder negativ |
| `IndexOutOfBounds-Exception` | dasselbe bei Listen |
| `ArithmeticException` | ganzzahlig durch 0 geteilt |
| `NumberFormatException` | `Integer.parseInt("abc")` |
| `InputMismatchException` | `nextInt()`, aber Text eingegeben |
| `ClassCastException` | Cast auf den falschen Typ |
| `FileNotFoundException` | Datei nicht gefunden |

## Fehlermeldung lesen
```text
Exception in thread "main"
java.lang.ArithmeticException: / by zero
    at Rechner.teile(Rechner.java:12)
    at Rechner.main(Rechner.java:5)
```

1. **Was?** Name und Text der Exception
2. **Wo?** Erste `at`-Zeile mit eigenem Code: Zeile 12
3. **Wie dorthin?** Darunter stehen die Aufrufer

## Debugger in IntelliJ
1. **Breakpoint:** Klick links neben die Zeile
2. Mit dem **Käfer-Symbol** starten
3. Variablenwerte unten ablesen

| Taste | Wirkung (Windows/Linux) |
|---|---|
| F8 | nächste Zeile |
| F7 | in die Methode hinein |
| Shift + F8 | aus der Methode heraus |
| F9 | weiter bis zum nächsten Breakpoint |

## Testen
<pre><code class="language-java" data-src="../../src/hse/programmieren/block7/cheatsheet/CheatSheet.java" data-region="testen"></code></pre>

**Was testen?**
- Normalfall: typische Werte
- Grenzfälle: 0, 1, Maximum, leerer Text, leere Liste
- Fehlerfälle: negative Zahl, `null`, falsche Eingabe

## Fehler systematisch finden
1. Fehler **nachstellen**: Bei welcher Eingabe tritt er auf?
2. **Eingrenzen:** Bis wohin stimmen die Werte noch?
3. **Eine** Sache ändern, dann erneut testen
4. Danach auch die alten Fälle noch einmal prüfen
