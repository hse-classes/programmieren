// region folie
package hse.programmieren.block2.folien.folie024;

import java.util.*;

public class VehicleApplication {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        float fuelBefore = 12.11f;
        float refueled = scanner.nextFloat();

        float fuelAfter = fuelBefore + refueled;

        System.out.println("Fuel after: " + fuelAfter);

    }
}
// endregion
