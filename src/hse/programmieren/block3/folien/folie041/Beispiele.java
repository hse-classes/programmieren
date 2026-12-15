package hse.programmieren.block3.folien.folie041;

public class Beispiele {

    static void beispiel1() throws Exception {
        // region beispiel1
        if (false) {
            System.out.println("Dieser Code wird nie ausgeführt");
        } else {
            System.out.println("Dieser Code wird ausgeführt");
        }
        // endregion
    }

    static void beispiel2() throws Exception {
        // region beispiel2
        int speed = 45;

        if (speed > 50) {
            System.out.println("Zu schnell - Strafe!");
        } else if (speed > 30) {
            System.out.println("Geschwindigkeit OK");
        } else {
            System.out.println("Zu langsam - Verkehrshindernis!");
        }
        // endregion
    }

    static void beispiel3() throws Exception {
        // region beispiel3
        int speed = 60;
        int speedLimit = 50;
        boolean hasLicense = true;
        int fuelLevel = 15;

        if (speed > speedLimit) {
            System.out.println("Zu schnell gefahren!");
        }

        if (hasLicense) {
            System.out.println("Darf fahren");
        } else {
            System.out.println("Darf nicht fahren");
        }

        if (fuelLevel > 10) {
            System.out.println("Genug Sprit vorhanden");
        } else {
            System.out.println("Tanken erforderlich");
        }

        if (hasLicense && fuelLevel > 5) {
            System.out.println("Fahrt kann beginnen");
        }
        // endregion
    }

    public static void main(String[] args) throws Exception {
        beispiel1();
        beispiel2();
        beispiel3();
    }
}
