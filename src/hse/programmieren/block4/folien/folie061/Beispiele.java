package hse.programmieren.block4.folien.folie061;

import java.util.concurrent.ArrayBlockingQueue;

public class Beispiele {

    static void beispiel1() throws Exception {
        // region beispiel1
        ArrayBlockingQueue<String> carQueue = new ArrayBlockingQueue<>(100);
        // endregion
    }

    static void beispiel2() throws Exception {
        // region beispiel2
        ArrayBlockingQueue<String> carQueue = new ArrayBlockingQueue<>(100);

        carQueue.add("BMW");
        carQueue.add("Audi");
        carQueue.add("Mercedes");
        carQueue.add("VW");

        String bmwOrException = carQueue.element(); // Erstes Element anschauen, Exception wenn leer
        String bmwOrNull = carQueue.peek(); // Erstes Element anschauen, null wenn leer
        String alsoBmwOrException = carQueue.remove(); // Erstes Element entfernen, Exception wenn leer
        String audiOrNull = carQueue.poll(); // Erstes Element entfernen, null wenn leer

        System.out.println(bmwOrException);
        System.out.println(bmwOrNull);
        System.out.println(alsoBmwOrException);
        System.out.println(audiOrNull);
        // endregion
    }

    public static void main(String[] args) throws Exception {
        beispiel1();
        beispiel2();
    }
}
