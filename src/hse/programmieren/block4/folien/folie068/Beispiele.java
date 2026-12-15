package hse.programmieren.block4.folien.folie068;

import java.util.*;

public class Beispiele {

    static void beispiel1() throws Exception {
        // region beispiel1
        String[] carArray = {"BMW", "Audi", "Mercedes", "VW"};
        for (String car : carArray) {
            System.out.println("Auto: " + car);
        }
        // endregion
    }

    static void beispiel2() throws Exception {
        // region beispiel2
        ArrayList<String> carList = new ArrayList<>(Arrays.asList("BMW", "Audi", "Mercedes", "VW"));
        for (String car : carList) {
            System.out.println("Auto: " + car);
        }
        // endregion
    }

    static void beispiel3() throws Exception {
        // region beispiel3
        HashSet<String> carSet = new HashSet<>(Arrays.asList("BMW", "Audi", "Mercedes", "VW"));
        for (String car : carSet) {
            System.out.println("Auto: " + car);
        }
        // endregion
    }

    static void beispiel4() throws Exception {
        // region beispiel4
        HashMap<String,Integer> carPrices = new HashMap<>();
        carPrices.put("BMW", 45000);
        carPrices.put("Audi",42000);
        carPrices.put("Mercedes", 55000);
        carPrices.put("VW",25000);
        for (Map.Entry<String,Integer> entry : carPrices.entrySet()) {
            System.out.println("Auto: " + entry.getKey() + ", Preis: " + entry.getValue());
        }
        // endregion
    }

    public static void main(String[] args) throws Exception {
        beispiel1();
        beispiel2();
        beispiel3();
        beispiel4();
    }
}
