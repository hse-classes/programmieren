package hse.programmieren.block3.folien.folie042;

public class Beispiele {

    static void beispiel1() throws Exception {
        // region beispiel1
        boolean hasLicense = true;
        int fuelLevel = 15;

        if (hasLicense) {
            if (fuelLevel > 10) {
                System.out.println("Kann fahren - alles OK");
            } else {
                System.out.println("Hat Führerschein, aber muss tanken");
            }
        } else {
            if (fuelLevel > 10) {
                System.out.println("Hat Sprit, aber keinen Führerschein");
            } else {
                System.out.println("Weder Führerschein noch Sprit");
            }
        }
        // endregion
    }

    public static void main(String[] args) throws Exception {
        beispiel1();
    }
}
