package hse.programmieren.block3.folien.folie038;

public class Beispiele {

    static void beispiel1() throws Exception {
        // region beispiel1
        int odometer = 50000;
        int serviceInterval = 50000;

        boolean hasKey = true;
        boolean hasLicense = true;
        boolean engineRunning = true;
        boolean fuelAvailable = true;
        boolean warningLight = false;
        boolean isWeekend = false;

        boolean canStart = hasKey && fuelAvailable;

        boolean needsAttention = warningLight || isWeekend;

        boolean engineOff = !engineRunning;
        // endregion
    }

    public static void main(String[] args) throws Exception {
        beispiel1();
    }
}
