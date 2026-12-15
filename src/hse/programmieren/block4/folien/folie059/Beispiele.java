package hse.programmieren.block4.folien.folie059;

import java.util.*;

public class Beispiele {

    static void beispiel1() throws Exception {
        // region beispiel1
        ArrayList<String> carBrands = new ArrayList<>();

        carBrands.add("BMW");
        carBrands.add("Audi");
        carBrands.add("Mercedes");
        carBrands.add("VW");

        String firstCar = carBrands.getFirst();
        String secondCar = carBrands.get(1);
        String lastCar = carBrands.getLast();

        System.out.println("Erstes Auto: " + firstCar);
        System.out.println("Zweites Auto: " + secondCar);
        System.out.println("Letztes Auto: " + lastCar);
        // endregion
    }

    static void beispiel2() throws Exception {
        // region beispiel2
        ArrayList<String> carBrands = new ArrayList<>();

        carBrands.add("BMW");
        carBrands.add("Audi");
        carBrands.add("Mercedes");
        carBrands.add("VW");

        carBrands.set(1, "Tesla");

        carBrands.remove("Mercedes");
        carBrands.removeFirst();

        System.out.println(carBrands);
        // endregion
    }

    public static void main(String[] args) throws Exception {
        beispiel1();
        beispiel2();
    }
}
