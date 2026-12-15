package hse.programmieren.block4.folien.folie063;

import java.util.*;

public class Beispiele {

    static void beispiel1() throws Exception {
        // region beispiel1
        HashMap<String, String> carOwners = new HashMap<>();
        // endregion
    }

    static void beispiel2() throws Exception {
        // region beispiel2
        HashMap<String, String> carOwners = new HashMap<>();

        carOwners.put("B-MW-123", "Max Mustermann");
        carOwners.put("A-UD-456", "Anna Schmidt");
        carOwners.put("M-ER-789", "Tom Weber");

        System.out.println(carOwners);
        // endregion
    }

    public static void main(String[] args) throws Exception {
        beispiel1();
        beispiel2();
    }
}
