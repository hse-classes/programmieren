package hse.programmieren.block6.cheatsheet;

// region subklasse
public class ElectricCar extends Vehicle
        implements Chargeable {
    private int battery;

    public ElectricCar(int wheels, int battery) {
        super(wheels);  // Konstruktor der Oberklasse
        this.battery = battery;
    }

    @Override
    public void drive() {
        battery -= 10;
    }

    @Override
    public void charge(int kWh) {
        battery += kWh;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", battery=" + battery;
    }
}
// endregion
