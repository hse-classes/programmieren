package hse.programmieren.block3.cheatsheet;

/** Code-Beispiele für das Cheat-Sheet von Block 3 (slides/block3/cheatsheet.md). */
public class CheatSheet {

    static void rechnen() {
        // region rechnen
        int a = 10;
        int b = 3;
        System.out.println(a + b); // 13
        System.out.println(a - b); // 7
        System.out.println(a * b); // 30
        System.out.println(a / b); // 3 (ganzzahlig!)
        System.out.println(a % b); // 1 (Rest)
        System.out.println(a / (double) b); // 3.333...
        // endregion
    }

    static void inkrement() {
        // region inkrement
        int a = 5;
        int vorher = ++a;  // a = 6, vorher = 6
        int b = 5;
        int nachher = b++; // b = 6, nachher = 5
        // endregion
        System.out.println(vorher + " " + nachher);
    }

    static void ifElse(int speed) {
        // region ifElse
        if (speed > 50) {
            System.out.println("Zu schnell");
        } else if (speed > 30) {
            System.out.println("OK");
        } else {
            System.out.println("Zu langsam");
        }
        // endregion
    }

    static void kombinieren(boolean hasLicense, int fuel, boolean warning) {
        // region kombinieren
        if (hasLicense && fuel > 5) {
            System.out.println("Fahrt kann beginnen");
        }
        if (fuel <= 5 || warning) {
            System.out.println("Bitte prüfen");
        }
        if (!hasLicense) {
            System.out.println("Darf nicht fahren");
        }
        // endregion
    }

    static void bereich(int age, String fuelType) {
        // region bereich
        boolean teen = age >= 13 && age <= 19;
        boolean even = age % 2 == 0;            // gerade?
        boolean diesel = fuelType.equals("Diesel");
        // endregion
        System.out.println(teen + " " + even + " " + diesel);
    }

    public static void main(String[] args) {
        rechnen();
        inkrement();
        ifElse(45);
        kombinieren(true, 15, false);
        bereich(18, "Diesel");
    }
}
