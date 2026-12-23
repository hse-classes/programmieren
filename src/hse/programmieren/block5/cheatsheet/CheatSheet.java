package hse.programmieren.block5.cheatsheet;

/** Code-Beispiele für das Cheat-Sheet von Block 5 (slides/block5/cheatsheet.md). */
public class CheatSheet {

    // region enum
    public enum CarType {
        SMALL, SUV, SPORT
    }
    // endregion

    static void enumNutzen() {
        // region enumNutzen
        CarType type = CarType.SUV;
        if (type == CarType.SUV) {      // == ist hier ok
            System.out.println(type);   // SUV
        }
        for (CarType t : CarType.values()) {
            System.out.println(t.ordinal() + " " + t.name());
        }
        CarType parsed = CarType.valueOf("SPORT");
        // endregion
        System.out.println(parsed);
    }

    static double switchEnum(CarType type) {
        // region switchEnum
        double price = switch (type) {
            case SMALL -> 39.99;
            case SUV -> 99.99;
            case SPORT -> 149.99;
        }; // Semikolon nicht vergessen!
        // endregion
        return price;
    }

    static int switchYield(String customer) {
        // region switchYield
        int discount = switch (customer) {
            case "PREMIUM", "VIP" -> 10;
            case "STAFF" -> {
                System.out.println("Mitarbeiter");
                yield 30;       // Wert aus einem Block
            }
            default -> 0;       // bei String Pflicht
        };
        // endregion
        return discount;
    }

    // region rekursion
    static int pow(int a, int n) {
        if (n == 0) {
            return 1;              // Basisfall
        }
        return a * pow(a, n - 1);  // Fortschritt
    }
    // pow(2, 3) = 2 * 2 * 2 * 1 = 8
    // endregion

    // region iteration
    static int powLoop(int a, int n) {
        int result = 1;
        for (int i = 0; i < n; i++) {
            result *= a;
        }
        return result;
    }
    // endregion

    // region umdrehen
    static String reverse(String text) {
        if (text.isEmpty()) {
            return "";
        }
        return reverse(text.substring(1)) + text.charAt(0);
    }
    // endregion

    // region record
    public record Car(String model, double price) {
    }
    // endregion

    static void recordNutzen() {
        // region recordNutzen
        Car car = new Car("Golf", 25000);
        System.out.println(car.model()); // kein get...
        System.out.println(car);
        // Car[model=Golf, price=25000.0]
        // endregion
    }

    static void strings() {
        String text = "Hallo";
        System.out.println(text.length() + " " + text.charAt(0) + " " + text.substring(1, 3) + " "
                + text.toUpperCase() + " " + text.indexOf("l") + " " + text.contains("all") + " "
                + text.startsWith("Ha") + " " + text.replace("l", "L") + " " + "ab".repeat(2) + " "
                + "a,b".split(",").length);
    }

    public static void main(String[] args) {
        enumNutzen();
        System.out.println(switchEnum(CarType.SUV));
        System.out.println(switchYield("STAFF"));
        System.out.println(pow(2, 3) + " " + powLoop(2, 3));
        System.out.println(reverse("Auto"));
        recordNutzen();
        strings();
    }
}
