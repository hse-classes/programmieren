package hse.programmieren.block8.folien.folie157;

import java.io.*;

public class Beispiele {

    static void beispiel1() throws Exception {
        // region beispiel1
        Writer writer = new FileWriter("_write.txt");
        writer.write("programmieren-1");
        writer.close();
        // endregion
    }

    public static void main(String[] args) throws Exception {
        beispiel1();
    }
}
