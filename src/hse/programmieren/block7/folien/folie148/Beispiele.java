package hse.programmieren.block7.folien.folie148;

import java.util.*;

public class Beispiele {

    static void beispiel1() throws Exception {
        // region beispiel1
        Scanner scanner = new Scanner(System.in);

        try {
            final Number number = scanner.nextInt();
            System.out.println(number);
        } catch (InputMismatchException exception) {
            System.err.println("hey, nur Zahlen erlaubt!");
        }
        // endregion
    }

    public static void main(String[] args) throws Exception {
        beispiel1();
    }
}
