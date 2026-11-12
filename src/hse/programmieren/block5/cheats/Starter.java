package hse.programmieren.block5.cheats;

public class Starter {

    public static void main(String[] args) {
        Cheatsheet cheatsheet = new Cheatsheet("value1"); // Initialisierung eines neuen Instanzobjekts bzw. Instanz oder Objekt mit einem Parameter
        cheatsheet.setCheatCode(CheatCode.FREE_BEER); // Aufruf eines Setters mit einem Enum-Parameter

        System.out.println("Cheatsheet ID: " + cheatsheet.getCheatCode()); // Ausgabe auf die Konsole und Aufruf eines Getters von der Instanz Cheatsheet

        while (cheatsheet.getGlobalValue() == null || cheatsheet.getGlobalValue() < 100) { // eine Schleife, die solange sich wiederholt, solange ein Wert null ist oder kleiner als der Wert 100 ist.
            if (cheatsheet.getGlobalValue() == null) { // Prüfung eines Wertes auf null in einer If-Bedingung
                cheatsheet.setGlobalValue(1); // Falls die Bedingung erfüllt ist, wird dieser Setter mit dem Parameter aufgerufen
            } else {
                cheatsheet.setGlobalValue(cheatsheet.getGlobalValue() + 1); // Falls die Bedingung nicht erfüllt ist, also false ist, dann zähle um 1 hoch
            }
            System.out.println(cheatsheet.getGlobalValue());
        }

        System.out.println("FINISHED");
    }
}
