package hse.programmieren.block6.cheatsheet;

import java.util.ArrayList;
import java.util.List;

/** Code-Beispiele für das Cheat-Sheet von Block 6 (slides/block6/cheatsheet.md). */
public class CheatSheet {

    public static class Bike extends Vehicle {
        public Bike() {
            super(2);
        }

        @Override
        public void drive() {
            System.out.println("Klingeling");
        }
    }

    static class Overload {
        // region overload
        void refuel(int liter) { }
        void refuel(int liter, String type) { }
        void refuel(double liter) { }
        // endregion
    }

    static void polymorphie() {
        // region polymorphie
        List<Vehicle> vehicles = new ArrayList<>();
        vehicles.add(new ElectricCar(4, 80));
        vehicles.add(new Bike());

        for (Vehicle v : vehicles) {
            v.drive(); // jedes Objekt fährt auf seine Art
        }
        // endregion
    }

    static void casting() {
        // region casting
        Vehicle v = new ElectricCar(4, 80);
        // v.charge(20);  Fehler: Vehicle kennt charge nicht

        if (v instanceof ElectricCar car) { // prüft + castet
            car.charge(20);
        }
        ElectricCar e = (ElectricCar) v;    // ohne Prüfung
        // endregion
        System.out.println(e);
    }

    public static void main(String[] args) {
        polymorphie();
        casting();
    }
}
