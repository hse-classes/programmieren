package hse.programmieren.block6.folien.folie131;

// region folie
public class CombustionCar extends Vehicle {

    private int fuelLevel;

    public CombustionCar(int wheels, int horsepower, int fuelLevel) {
        super(wheels, horsepower);
        this.fuelLevel = fuelLevel;
    }

    public int refuel(int fuel) {
        return this.fuelLevel += fuel;
    }

    @Override
    public void drive() {
        this.fuelLevel -= 50;
        System.out.println("Vroom vroom");
    }

    @Override
    public String toString() {
        return "CombustionCar{" + super.toString() + ", fuelLevel=" + fuelLevel + "}";
    }
}
// endregion
