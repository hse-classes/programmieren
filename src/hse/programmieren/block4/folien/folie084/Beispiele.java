package hse.programmieren.block4.folien.folie084;

public class Beispiele {

    static void beispiel1() throws Exception {
        // region beispiel1
        Car car = new Car();

        car.drive();

        System.out.println(car.speed);

        car.stop();

        System.out.println(car.speed);
        // endregion
    }

    public static void main(String[] args) throws Exception {
        beispiel1();
    }
}
