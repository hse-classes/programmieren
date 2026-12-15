package hse.programmieren.block4.folien.folie067;

import java.util.*;

public class Beispiele {

    static void beispiel1() throws Exception {
        // region beispiel1
        ArrayList<String> cars = new ArrayList<>();
        cars.add("BMW");
        cars.add("Audi");
        cars.add("Mercedes");
        cars.add("VW");
        // endregion
    }

    static void beispiel2() throws Exception {
        List<String> cars = new ArrayList<>(List.of("BMW", "Audi", "Mercedes", "VW"));
        // region beispiel2
        for (int i = 0; i < cars.size(); i++) {
            System.out.println("Auto : " + cars.get(i));
        }
        // endregion
    }

    static void beispiel3() throws Exception {
        List<String> cars = new ArrayList<>(List.of("BMW", "Audi", "Mercedes", "VW"));
        // region beispiel3
        for (String car : cars) {
            System.out.println("Auto : " + car);
        }
        // endregion
    }

    static void beispiel4() throws Exception {
        List<String> cars = new ArrayList<>(List.of("BMW", "Audi", "Mercedes", "VW"));
        // region beispiel4
        Iterator<String> it = cars.iterator();
        while (it.hasNext()) {
            String car = it.next();
            System.out.println("Auto : " + car);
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
