package hse.programmieren.block4.folien.folie052;

import java.util.*;

public class Beispiele {

    static void beispiel1() throws Exception {
        // region beispiel1
        System.out.println("Reifendruckkontrolle:");

        for (int tire = 1; tire <= 4; tire++) {
            System.out.println("Prüfe Reifen " + tire);

            int pressure = (new Random().nextInt(10)) + 15;
            System.out.println("Druck: " + pressure + " bar");

            if (pressure >= 20) {
                System.out.println("Reifen " + tire + " OK");
                continue;
            }

            System.out.println("WARNUNG: Reifen " + tire + " zu wenig Druck!");
            System.out.println("Reifen " + tire + " muss aufgepumpt werden");
        }
        System.out.println("Reifenkontrolle beendet");
        // endregion
    }

    public static void main(String[] args) throws Exception {
        beispiel1();
    }
}
