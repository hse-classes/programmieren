package hse.programmieren.block4.folien.folie062;

import java.util.concurrent.ArrayBlockingQueue;

public class Beispiele {

    static void beispiel1() throws Exception {
        // region beispiel1
        ArrayBlockingQueue<String> carQueue = new ArrayBlockingQueue<>(4);

        carQueue.add("BMW");
        carQueue.add("Audi");
        carQueue.add("Mercedes");
        carQueue.add("VW");

        carQueue.add("Porsche");
        carQueue.put("Porsche");
        carQueue.offer("Porsche");
        // endregion
    }

    public static void main(String[] args) throws Exception {
        beispiel1();
    }
}
