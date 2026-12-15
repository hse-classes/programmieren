package hse.programmieren.block4.folien.folie057;

public class Beispiele {

    static void beispiel1() throws Exception {
        // region beispiel1
        String[] carBrands = {"BMW", "Audi", "Mercedes", "VW", "Opel"};

        int arrayLength = carBrands.length;
        System.out.println("Anzahl Autos: " + arrayLength);
        // endregion
    }

    static void beispiel2() throws Exception {
        // region beispiel2
        String[] carBrands = {"BMW", "Audi", "Mercedes", "VW", "Opel"};

        carBrands[1] = "Tesla";

        System.out.println(carBrands[1]);
        // endregion
    }

    public static void main(String[] args) throws Exception {
        beispiel1();
        beispiel2();
    }
}
