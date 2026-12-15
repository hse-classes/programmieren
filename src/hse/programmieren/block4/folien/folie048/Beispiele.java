package hse.programmieren.block4.folien.folie048;

public class Beispiele {

    static void beispiel1() throws Exception {
        // region beispiel1
        for (int i = 1; i <= 10; i++) {
            System.out.println("Hup-hup " + i);
        }
        // endregion
    }

    static void beispiel2() throws Exception {
        // region beispiel2
        boolean engineWarm = false;
        int temperature = 20;

        while (!engineWarm) {
            temperature += 10;
            System.out.println("Motor: " + temperature + "°C");

            if (temperature >= 90) {
                engineWarm = true;
            }
        }
        // endregion
    }

    public static void main(String[] args) throws Exception {
        beispiel1();
        beispiel2();
    }
}
