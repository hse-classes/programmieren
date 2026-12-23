package hse.programmieren.block9.cheatsheet;

import java.util.ArrayList;
import java.util.List;

// region manager
public class VehicleManager {
    private final List<Vehicle> vehicles =
            new ArrayList<>();

    public void add(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    public void printAll() {
        for (Vehicle v : vehicles) {
            System.out.println(v);
        }
    }
}
// endregion
