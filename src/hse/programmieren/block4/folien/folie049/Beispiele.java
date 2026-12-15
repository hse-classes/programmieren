package hse.programmieren.block4.folien.folie049;

import java.util.*;

public class Beispiele {

    static void beispiel1() throws Exception {
        // region beispiel1
        int choice;

        do {
            System.out.println("=== FAHRZEUG MENU ===");
            System.out.println("1. Motor starten");
            System.out.println("2. Tanken");
            System.out.println("3. Beenden");
            System.out.print("Wähle: ");

            choice = new Scanner(System.in).nextInt();
            System.out.println(choice);

        } while (choice != 3);

        System.out.println("Programm beendet");
        // endregion
    }

    public static void main(String[] args) throws Exception {
        beispiel1();
    }
}
