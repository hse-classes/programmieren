package hse.programmieren.block4.folien.folie086;

public class Beispiele {

    static void beispiel1() throws Exception {
        // region beispiel1
        Car car1 = new Car("VW");
        car1.color = "red";
        Car car2 = new Car("BMW");
        car2.color = "green";

        System.out.println(car1.color);
        System.out.println(car2.color);
        // endregion
    }

    static void beispiel2() throws Exception {
        // region beispiel2
        Car car1 = new Car("VW");
        car1.color = "red";
        Car car2 = new Car("BMW");
        car2.color = "green";

        System.out.println(car1.color);
        System.out.println(car2.color);
        // endregion
    }

    public static void main(String[] args) throws Exception {
        beispiel1();
        beispiel2();
    }
}
