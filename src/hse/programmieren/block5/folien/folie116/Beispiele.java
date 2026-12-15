package hse.programmieren.block5.folien.folie116;

public class Beispiele {

    // region member1
    static int pow(int a, int n) {
        if (n == 0) return 1;
        return a * pow(a, n - 1);
    }
    // endregion

}
