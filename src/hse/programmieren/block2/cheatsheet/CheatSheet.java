package hse.programmieren.block2.cheatsheet;

import java.util.Scanner;

/** Code-Beispiele für das Cheat-Sheet von Block 2 (slides/block2/cheatsheet.md). */
public class CheatSheet {

    static void variablen() {
        // region variablen
        int speed = 50;       // Typ Name = Wert;
        speed = 80;           // neuer Wert, ohne Typ
        final int wheels = 4; // final: nicht änderbar

        long date = 315532800000L; // L bei long
        float fuel = 12.5f;        // f bei float
        double price = 19999.99;
        char gear = 'P';           // einfache '
        String brand = "BMW";      // doppelte "
        boolean started = true;
        // endregion
    }

    static void ausgabe() {
        int speed = 50;
        // region ausgabe
        System.out.println("Mit Zeilenumbruch");
        System.out.print("Ohne Zeilenumbruch");
        System.out.println("Tempo: " + speed);
        // endregion
    }

    static void eingabe() {
        // region eingabe
        Scanner scanner = new Scanner(System.in);

        String name = scanner.nextLine(); // Zeile
        int age = scanner.nextInt();      // Ganzzahl
        double km = scanner.nextDouble(); // Kommazahl
        // endregion
        System.out.println(name + age + km);
    }

    static void methoden() {
        // region aufruf
        String text = new String("Auto"); // Konstruktor
        int length = text.length();       // Methode
        // endregion
        System.out.println(length);
    }

    public static void main(String[] args) {
        variablen();
        ausgabe();
        methoden();
        eingabe();
    }
}
