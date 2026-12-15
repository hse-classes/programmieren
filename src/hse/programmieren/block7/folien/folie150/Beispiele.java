package hse.programmieren.block7.folien.folie150;

import java.util.*;

public class Beispiele {

    static void beispiel1() throws Exception {
        // region beispiel1
        Scanner scanner = new Scanner(System.in);

        final Number number = scanner.nextInt();

        if (number.equals(0)) {
            throw new RuntimeException("Ungültige Zahl, Programm wird gestoppt");
        }

        System.out.println(number);
        // endregion
    }

    public static void main(String[] args) throws Exception {
        beispiel1();
    }
}
