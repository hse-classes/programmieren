package hse.programmieren.block4.folien.folie056;

public class Beispiele {

    static void beispiel1() throws Exception {
        // region beispiel1
        String[] carBrands = new String[5];

        carBrands[0] = "BMW";
        carBrands[1] = "Audi";
        carBrands[2] = "Mercedes";
        carBrands[3] = "VW";
        carBrands[4] = "Opel";
        // endregion
    }

    static void beispiel2() throws Exception {
        // region beispiel2
        String[] carBrands = {"BMW", "Audi", "Mercedes", "VW", "Opel"};
        // endregion
    }

    public static void main(String[] args) throws Exception {
        beispiel1();
        beispiel2();
    }
}
