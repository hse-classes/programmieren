package hse.programmieren.block4.folien.folie047;

public class Beispiele {

    static void beispiel1() throws Exception {
        // region beispiel1
        int i = 1;
        while (i <= 5) {
            System.out.println("Runde " + i);
            i++;
        }
        // endregion
    }

    static void beispiel2() throws Exception {
        // region beispiel2
        int fuel = 15;
        int maxTank = 50;

        System.out.println("Tanken startet bei " + fuel + "L");

        while (fuel < maxTank) {
            fuel += 5;
            System.out.println("Tank: " + fuel + "L");
        }

        System.out.println("Tank voll!");
        // endregion
    }

    public static void main(String[] args) throws Exception {
        beispiel1();
        beispiel2();
    }
}
