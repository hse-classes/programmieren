package hse.programmieren.block4.cheatsheet;

// region klasse
public class Car {
    private String brand;        // Eigenschaft
    private int speed;
    public static int count = 0; // gehört der Klasse

    public Car(String brand) {   // Konstruktor
        this.brand = brand;
        count++;
    }

    public void drive() {        // ohne Rückgabe
        speed = 50;
    }

    public int getSpeed() {      // Getter
        return speed;
    }
}
// endregion
