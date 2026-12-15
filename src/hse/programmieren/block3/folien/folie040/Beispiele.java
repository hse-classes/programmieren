package hse.programmieren.block3.folien.folie040;

public class Beispiele {

    static void beispiel1() throws Exception {
        // region beispiel1
        if (true) {
            System.out.println("Dieser Code wird immer ausgeführt");
        }
        // endregion
    }

    static void beispiel2() throws Exception {
        // region beispiel2
        if (false) {
            System.out.println("Dieser Code wird nie ausgeführt");
        }
        // endregion
    }

    public static void main(String[] args) throws Exception {
        beispiel1();
        beispiel2();
    }
}
