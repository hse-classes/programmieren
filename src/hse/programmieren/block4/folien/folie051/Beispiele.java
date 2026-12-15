package hse.programmieren.block4.folien.folie051;

import java.util.*;

public class Beispiele {

    static void beispiel1() throws Exception {
        // region beispiel1
        System.out.println("Suche Parkplatz...");

        for (int spot = 1; spot <= 20; spot++) {
            System.out.println("Prüfe Parkplatz " + spot);

            int random = (new Random().nextInt(4)) + 1;
            if (random == 1) {
                System.out.println("Parkplatz " + spot + " ist frei!");
                break;
            }
            System.out.println("Parkplatz " + spot + " belegt");
        }
        System.out.println("Parkplatzsuche beendet");
        // endregion
    }

    static void beispiel2() throws Exception {
        // region beispiel2
        System.out.println("Suche Parkplatz...");

        int spot = 1;
        while (spot <= 20) {
            System.out.println("Prüfe Parkplatz " + spot);

            int random = (new Random().nextInt(4)) + 1;
            if (random == 1) {
                System.out.println("Parkplatz " + spot + " ist frei!");
                break;
            }
            System.out.println("Parkplatz " + spot + " belegt");
            spot++;
        }
        System.out.println("Parkplatzsuche beendet");
        // endregion
    }

    public static void main(String[] args) throws Exception {
        beispiel1();
        beispiel2();
    }
}
