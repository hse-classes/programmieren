package hse.programmieren.block4.folien.folie064;

import java.util.*;

public class Beispiele {

    static void beispiel1() throws Exception {
        // region beispiel1
        HashMap<String, String> carOwners = new HashMap<>();

        carOwners.put("B-MW-123", "Max Mustermann");
        carOwners.put("A-UD-456", "Anna Schmidt");
        carOwners.put("M-ER-789", "Tom Weber");

        String owner = carOwners.get("B-MW-123");
        String unknown = carOwners.get("X-XX-999");

        System.out.println("Besitzer von B-MW-123: " + owner);
        System.out.println("Besitzer von X-XX-999: " + unknown);

        boolean exists = carOwners.containsKey("A-UD-456");
        boolean hasOwner = carOwners.containsValue("Tom Weber");
        String removed = carOwners.remove("M-ER-789");

        System.out.println("Entfernt: " + removed);
        System.out.println("Nach Entfernung: " + carOwners);
        // endregion
    }

    public static void main(String[] args) throws Exception {
        beispiel1();
    }
}
