package hse.programmieren.block6.folien.folie131;

// region folie
public class Vehicle {
    protected int wheels;
    protected int horsepower;

    public Vehicle(int wheels, int horsepower) {
        this.wheels = wheels;
        this.horsepower = horsepower;
    }

    public void drive() {
    }

    @Override
    public String toString() {
        return "wheels=" + wheels + ", horsepower=" + horsepower;
    }
}
// endregion
