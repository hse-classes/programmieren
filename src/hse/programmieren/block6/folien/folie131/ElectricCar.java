package hse.programmieren.block6.folien.folie131;

// region folie
public class ElectricCar extends Vehicle {

    private int batteryLevel;

    public ElectricCar(int wheels, int horsepower, int batteryLevel) {
        super(wheels, horsepower);
        this.batteryLevel = batteryLevel;
    }

    public void charge(int kWh) {
        this.batteryLevel += kWh;
    }

    @Override
    public void drive() {
        this.batteryLevel -= 100;
        System.out.println("Whirr...");
    }

    @Override
    public String toString() {
        return "ElectricCar{" + super.toString() + ", batteryLevel=" + batteryLevel + "}";
    }
}
// endregion
