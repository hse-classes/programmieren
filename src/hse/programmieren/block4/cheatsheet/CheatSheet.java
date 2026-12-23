package hse.programmieren.block4.cheatsheet;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/** Code-Beispiele für das Cheat-Sheet von Block 4 (slides/block4/cheatsheet.md). */
public class CheatSheet {

    static void schleifen() {
        // region schleifen
        for (int i = 0; i < 3; i++) {  // Anzahl bekannt
            System.out.println(i);     // 0 1 2
        }
        int fuel = 15;
        while (fuel < 50) {            // solange wahr
            fuel += 5;
        }
        do {                           // mindestens 1x
            fuel--;
        } while (fuel > 0);
        // endregion
    }

    static void arrays() {
        // region arrays
        int[] speeds = new int[3];          // {0, 0, 0}
        String[] cars = {"BMW", "Audi"};
        cars[1] = "VW";                     // Index ab 0
        String last = cars[cars.length - 1];
        // endregion
        System.out.println(speeds.length + last);
    }

    static void durchlaufen() {
        List<String> cars = new ArrayList<>(List.of("BMW", "Audi"));
        Map<String, Integer> prices = new HashMap<>(Map.of("BMW", 45000));
        // region durchlaufen
        for (String car : cars) {       // alle Elemente
            System.out.println(car);
        }
        for (Map.Entry<String, Integer> e : prices.entrySet()) {
            System.out.println(e.getKey() + e.getValue());
        }
        Iterator<String> it = cars.iterator();
        while (it.hasNext()) {          // beim Durchlaufen
            if (it.next().equals("BMW")) { // löschen
                it.remove();
            }
        }
        // endregion
    }

    static void objekte() {
        // region objekte
        Car car = new Car("VW");
        car.drive();
        System.out.println(car.getSpeed()); // 50
        System.out.println(Car.count);      // 1
        // endregion
    }

    static void umwandeln() {
        // region umwandeln
        double d = 5;                   // 5.0 automatisch
        int i = (int) 9.7;              // 9, abgeschnitten
        int n = Integer.parseInt("42"); // Text zu Zahl
        Integer boxed = 42;             // Autoboxing
        // endregion
        System.out.println(d + i + n + boxed);
    }

    public static void main(String[] args) {
        schleifen();
        arrays();
        durchlaufen();
        objekte();
        umwandeln();
    }
}
