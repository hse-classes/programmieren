package hse.programmieren.block4.folien.folie074;

public class Beispiele {

    static void beispiel1() throws Exception {
        // region beispiel1
        double d = 9.7;
        int i = (int) d; // 9 (Bruch abgeschnitten)
        System.out.println(i);
        // endregion
    }

    public static void main(String[] args) throws Exception {
        beispiel1();
    }
}
