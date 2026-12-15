package hse.programmieren.block4.folien.folie066;

public class Beispiele {

    static void beispiel1() throws Exception {
        // region beispiel1
        String[] cars = {"BMW", "Audi", "Mercedes", "VW"};

        for (int i = 0; i < cars.length; i++) {
            System.out.println("Auto " + (i+1) + ": " + cars[i]);
        }
        // endregion
    }

    public static void main(String[] args) throws Exception {
        beispiel1();
    }
}
