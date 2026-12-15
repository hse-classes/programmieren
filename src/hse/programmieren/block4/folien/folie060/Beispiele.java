package hse.programmieren.block4.folien.folie060;

import java.util.*;

public class Beispiele {

    static void beispiel1() throws Exception {
        // region beispiel1
        HashSet<String> carBrands = new HashSet<>();
        // endregion
    }

    static void beispiel2() throws Exception {
        // region beispiel2
        HashSet<String> carBrands = new HashSet<>();

        carBrands.add("BMW");
        carBrands.add("Audi");
        carBrands.add("Mercedes");
        carBrands.add("BMW");
        // endregion
    }

    public static void main(String[] args) throws Exception {
        beispiel1();
        beispiel2();
    }
}
