package hse.programmieren.block8.cheatsheet;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

/** Code-Beispiele für das Cheat-Sheet von Block 8 (slides/block8/cheatsheet.md). */
public class CheatSheet {

    static void suchen() {
        // region suchen
        List<String> names = new ArrayList<>();
        names.add("SWR3");
        names.add("BigFM");

        if (names.contains("BigFM")) {
            int pos = names.indexOf("BigFM"); // 1
            System.out.println("Position: " + pos);
        }
        // endregion
    }

    static void sortieren(List<String> names, List<Station> stations) {
        // region sortieren
        Collections.sort(names);    // alphabetisch
        Collections.reverse(names); // umdrehen

        Collections.sort(stations); // nutzt compareTo
        stations.sort(Comparator.comparing(Station::getName));
        // endregion
    }

    static List<String> lesen() throws FileNotFoundException {
        // region lesen
        List<String> lines = new ArrayList<>();
        Scanner scanner = new Scanner(new File("_read.txt"));
        while (scanner.hasNextLine()) {
            lines.add(scanner.nextLine());
        }
        scanner.close();
        // endregion
        return lines;
    }

    static void schreiben() {
        // region schreiben
        try {
            Writer writer = new FileWriter("_write.txt");
            writer.write("programmieren-1\n");
            writer.close(); // sonst fehlt evtl. Text
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
        // endregion
    }

    static Station zerlegen() {
        // region zerlegen
        String line = "BigFM,89.5";
        String[] parts = line.split(",");
        double frequency = Double.parseDouble(parts[1]);
        Station station = new Station(parts[0], frequency);
        // endregion
        return station;
    }

    public static void main(String[] args) throws FileNotFoundException {
        suchen();
        List<Station> stations = new ArrayList<>(List.of(new Station("SWR3", 92.2), zerlegen()));
        sortieren(new ArrayList<>(List.of("SWR3", "BigFM")), stations);
        System.out.println(stations.getFirst().getName());
        System.out.println(stations.contains(new Station("SWR3", 0)));
        System.out.println(lesen());
        schreiben();
    }
}
