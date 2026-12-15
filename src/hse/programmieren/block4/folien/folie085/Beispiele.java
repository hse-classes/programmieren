package hse.programmieren.block4.folien.folie085;

public class Beispiele {

    static void beispiel1() throws Exception {
        // region beispiel1
        Car car = new Car();
        // endregion
    }

    static void beispiel2() throws Exception {
        // region beispiel2
        Car car = new Car("VW");
        // endregion
    }

    public static void main(String[] args) throws Exception {
        beispiel1();
        beispiel2();
    }
}
