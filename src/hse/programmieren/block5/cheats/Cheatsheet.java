package hse.programmieren.block5.cheats;

import java.util.ArrayList;

public class Cheatsheet { // öffentlich sichtbare Klasse

    private String someValue; // nur für dieses Object/Instanz sichtbare Variable bzw. Feldvariable oder Eigenschaft
    private static Integer GLOBAL_VALUE; // nur für diese Klasse sichtbare Konstantenvariable bzw. globale Eigenschaft
    private CheatCode cheatCode = CheatCode.FREE_BEER; // wieder eine Feldvariable mit initialem Wert
    private final ArrayList<Lecture> lectures; // wieder eine Feldvariable, aber ohne initialen Wert. Diese Variable ist final, das bedeutet, man kann nie wieder ein neues Objekt zuweisen. Es ist eine Liste die eine dynamische Anzahl an Werten speichern kann, die alle den Typen Lecture haben

    public Cheatsheet(String someValue) { // Konstruktor mit genau einem Übergabeparameter
        this.someValue = someValue; // Wertzuweisung an die Feldvariable
        this.lectures = new ArrayList<>(); // Initialisierung darf auch im Konstruktor passieren, auch wenn es keinen Übergabeparameter gibt
    }

    public void printSomeValue() { // Methode ohne Rückgabewert und ohne Übergabeparameter
        System.out.println(this.someValue); // Ausgabe auf die Konsole der Feldvariable, println ist eine Methode vom PrintStream namens out, welches statisch ist.
    }

    public String doubleSomeValue() { // Methode mit Rückgabewert aber ohne Übergabeparameter
        return this.someValue + this.someValue; // Ein Return Wert, der sich aus der Concatination zweier Strings ergibt.
    }

    public void setSomeValue(String someValue) { // Klassischer Setter, der Name verpflichtet einen Übergabeparameter bereitzustellen.
        this.someValue = someValue; // Setzen des neuen Wertes, ähnlich wie im Konstruktor
    }

    public String getSomeValue() { // Klassischer Getter, der Name verpflichtet keinen Übergabeparameter bereitzustellen aber einen Rückgabewert bereitzustellen
        return this.someValue;
    }

    public Integer getGlobalValue() { // Getter für den global verfügbaren Wert. Es ist möglich statische Konstanten in einer nicht-statischen Methode aufzurufen, wie hier.
        return GLOBAL_VALUE;
    }

    public void setGlobalValue(Integer globalValue) {
        GLOBAL_VALUE = globalValue;
    }

    public CheatCode getCheatCode() { // Ein weiterer Getter, das Pattern wiederholt sich, nur ist hier ein anderer Rückgabewert
        return cheatCode;
    }

    public void setCheatCode(final CheatCode cheatCode) { // Ein weiterer Setter, das Pattern wiederholt sich, nur ist hier ein anderer Typ im Parameter
        this.cheatCode = cheatCode;
    }

    public ArrayList<Lecture> getLectures() {
        return lectures;
    }
}
