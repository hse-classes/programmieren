package hse.programmieren.block6.cheatsheet;

// region basis
public abstract class Vehicle {
    protected int wheels;

    public Vehicle(int wheels) {
        this.wheels = wheels;
    }

    public abstract void drive(); // ohne Rumpf

    @Override
    public String toString() {
        return "wheels=" + wheels;
    }
}
// endregion
