package hse.programmieren.block4.folien.folie086b;

public class Beispiele {

    static void beispiel3() {
        // region beispiel3
        Car car1 = new Car("VW");
        Car.color = "red";
        Car car2 = new Car("BMW");
        Car.color = "green";

        System.out.println(Car.color);
        System.out.println(Car.color);
        // endregion
    }

    public static void main(String[] args) {
        beispiel3();
    }
}
