package hse.programmieren.block3.folien.folie037;

public class Beispiele {

    static void beispiel1() throws Exception {
        // region beispiel1
        int currentSpeed = 50;
        int speedLimit = 50;
        String fuelType = "Diesel";
        String requiredFuel = "Benzin";
        int odometer = 50000;
        int serviceInterval = 50000;
        int price = 25000;
        int minimumSpeed = 30;

        boolean speedOk = currentSpeed == speedLimit;
        boolean wrongFuel = fuelType != requiredFuel;
        boolean tooFast = currentSpeed > speedLimit;
        boolean tooSlow = currentSpeed < minimumSpeed;
        boolean serviceNeeded = odometer >= serviceInterval;
        boolean affordable = price <= 30000;
        // endregion
    }

    public static void main(String[] args) throws Exception {
        beispiel1();
    }
}
