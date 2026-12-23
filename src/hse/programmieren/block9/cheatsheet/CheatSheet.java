package hse.programmieren.block9.cheatsheet;

import java.util.Scanner;

/** Code-Beispiele für das Cheat-Sheet von Block 9 (slides/block9/cheatsheet.md). */
public class CheatSheet {

    // region befehle
    enum Command {
        HELP, BUILD, LIST, EXIT, UNKNOWN;

        static Command parse(String input) {
            return switch (input.trim().toLowerCase()) {
                case "help" -> HELP;
                case "build" -> BUILD;
                case "list" -> LIST;
                case "exit" -> EXIT;
                default -> UNKNOWN;
            };
        }
    }
    // endregion

    // region schleife
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        VehicleManager manager = new VehicleManager();
        boolean running = true;

        while (running) {
            System.out.print("> ");
            switch (Command.parse(scanner.nextLine())) {
                case HELP -> System.out.println(
                        "help, build, list, exit");
                case BUILD -> manager.add(build(scanner));
                case LIST -> manager.printAll();
                case EXIT -> running = false;
                case UNKNOWN -> System.out.println("help?");
            }
        }
    }
    // endregion

    // region einlesen
    static Vehicle build(Scanner scanner) {
        System.out.print("Modell: ");
        String model = scanner.nextLine();
        Color color = readColor(scanner);
        return new Vehicle(model, color,
                Engine.ELECTRIC, 30000);
    }

    static Color readColor(Scanner scanner) {
        while (true) { // fragt, bis die Eingabe passt
            System.out.print("Farbe (RED, BLUE, BLACK): ");
            try {
                String input = scanner.nextLine();
                return Color.valueOf(input.toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Unbekannte Farbe");
            }
        }
    }
    // endregion
}
