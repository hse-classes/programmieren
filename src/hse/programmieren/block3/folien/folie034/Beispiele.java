package hse.programmieren.block3.folien.folie034;

public class Beispiele {

    static void beispiel1() throws Exception {
        // region beispiel1
        int speed = 50;
        int fuel = 30;
        int distance = 100;

        speed = 60;
        speed += 10;
        fuel -= 5;
        distance *= 2;
        distance /= 4;
        speed %= 30;

        int counter = 5;
        counter++;
        counter--;

        int a = 5;
        int result1 = ++a;

        int b = 5;
        int result2 = b++;
        // endregion
    }

    public static void main(String[] args) throws Exception {
        beispiel1();
    }
}
