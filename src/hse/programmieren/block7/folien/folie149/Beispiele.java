package hse.programmieren.block7.folien.folie149;

import java.util.*;

public class Beispiele {

    static void beispiel1() throws Exception {
        // region beispiel1
        Scanner scanner = new Scanner(System.in);

        final Number number = scanner.nextInt();

        if (number.equals(0)) {
            System.err.println("Nimm eine positive Zahl");
        }

        System.out.println(number);
        // endregion
    }

    public static void main(String[] args) throws Exception {
        beispiel1();
    }
}
