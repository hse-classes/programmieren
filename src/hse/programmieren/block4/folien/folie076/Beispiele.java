package hse.programmieren.block4.folien.folie076;

public class Beispiele {

    static void beispiel1() throws Exception {
        // region beispiel1
        int x = Integer.MAX_VALUE;
        int y = x + 1; // Überlauf ⇒ Integer.MIN_VALUE
        System.out.println(y == Integer.MIN_VALUE);
        // endregion
    }

    static void beispiel2() throws Exception {
        // region beispiel2
        int x = 3;
        int y = 2;
        System.out.println(x / y); // 1 (Ganzzahl)
        System.out.println(y / x); // 0 (Ganzzahl)
        System.out.println(y / (double) x); // 1.5 (Fließkommazahl)
        // endregion
    }

    public static void main(String[] args) throws Exception {
        beispiel1();
        beispiel2();
    }
}
