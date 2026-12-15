package hse.programmieren.block4.folien.folie077;

public class Beispiele {

    static void beispiel1() throws Exception {
        // region beispiel1
        Integer boxed = 42;     // Autoboxing von int → Integer
        int primitive = boxed;  // Unboxing von Integer → int
        // endregion
    }

    public static void main(String[] args) throws Exception {
        beispiel1();
    }
}
