package hse.programmieren.block5;

import hse.programmieren.block5.aufgaben.aufgabe1.Color;

import java.util.Objects;

public final class ClassicCar extends Object {

    private final String model;
    private final Color color;
    private final double price;

    public ClassicCar(String model, Color color, double price) {
        this.model = model;
        this.color = color;
        this.price = price;
    }

    public String model() {
        return model;
    }

    public Color color() {
        return color;
    }

    public double price() {
        return price;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (ClassicCar) obj;
        return Objects.equals(this.model, that.model) &&
                Objects.equals(this.color, that.color) &&
                Double.doubleToLongBits(this.price) == Double.doubleToLongBits(that.price);
    }

    @Override
    public int hashCode() {
        return Objects.hash(model, color, price);
    }

    @Override
    public String toString() {
        return "ClassicCar[" +
                "model=" + model + ", " +
                "color=" + color + ", " +
                "price=" + price + ']';
    }


}
