package hse.programmieren.block7.cheatsheet;

import java.util.InputMismatchException;
import java.util.Scanner;

/** Code-Beispiele für das Cheat-Sheet von Block 7 (slides/block7/cheatsheet.md). */
public class CheatSheet {

    static void abfangen() {
        Scanner scanner = new Scanner(System.in);
        // region abfangen
        try {
            int number = scanner.nextInt(); // kann scheitern
            System.out.println(100 / number);
        } catch (InputMismatchException e) {
            System.err.println("Nur Zahlen erlaubt!");
        } catch (ArithmeticException e) {
            System.err.println(e.getMessage()); // / by zero
        } finally {
            System.out.println("Läuft immer");
        }
        // endregion
    }

    // region werfen
    static void setSpeed(int speed) {
        if (speed < 0) {
            throw new IllegalArgumentException(
                    "Tempo negativ: " + speed);
        }
        System.out.println("Tempo: " + speed);
    }
    // endregion

    // region throws
    static void warten() throws InterruptedException {
        Thread.sleep(1000); // Aufrufer muss sich kümmern
    }
    // endregion

    // region testen
    static int max(int a, int b) {
        return a > b ? a : b;
    }

    static void testMax() {
        check(max(1, 2) == 2, "zweite Zahl größer");
        check(max(5, 5) == 5, "gleich groß");
        check(max(-3, -7) == -3, "negative Zahlen");
    }

    static void check(boolean ok, String name) {
        String result = ok ? "OK: " : "FEHLER: ";
        System.out.println(result + name);
    }
    // endregion

    public static void main(String[] args) throws InterruptedException {
        testMax();
        setSpeed(50);
        warten();
        abfangen();
    }
}
