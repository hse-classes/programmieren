package hse.programmieren.block6;

import java.util.ArrayList;
import java.util.List;

public class CastingVsInstanceOf {

    public static void main(String[] args) {
        List<String> strings = new ArrayList<>();
        strings.add("Hello");
        strings.add("World");

        for (String s : strings) {
            System.out.println(s);
        }

        // region folie143
        List<Object> objects = new ArrayList<>();
        objects.add("Hello");
        objects.add(123);

        for (final Object o : objects) {
            if (o instanceof String s) {
                System.out.println(s);
            } else if (o instanceof Integer i) {
                System.out.println(i);
            }
        }
        // endregion

        List<Car> cars = new ArrayList<>();
        cars.add(new FastCar());
        cars.add(new SlowCar());

        for (final Car c : cars) {
            System.out.println(c);
        }

    }

    // region folie144
    static class FastCar extends Car {

        @Override
        public String toString() {
            return "FastCar";
        }

    }

    static class SlowCar extends Car {

        @Override
        public String toString() {
            return "SlowCar";
        }

    }

    static class Car {

    }
    // endregion
}
