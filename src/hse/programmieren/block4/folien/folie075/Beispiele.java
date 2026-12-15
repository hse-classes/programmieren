package hse.programmieren.block4.folien.folie075;

public class Beispiele {

    static void beispiel1() throws Exception {
        // region beispiel1
        double d = 5; // 5 → 5.0
        System.out.println(d);
        // endregion
    }

    static void beispiel2() throws Exception {
        // region beispiel2
        int a = 5;
        String s = "Auto";
        System.out.println(a + s); // "5Auto"
        System.out.println(s + a); // "Auto5"
        // endregion
    }

    public static void main(String[] args) throws Exception {
        beispiel1();
        beispiel2();
    }
}
