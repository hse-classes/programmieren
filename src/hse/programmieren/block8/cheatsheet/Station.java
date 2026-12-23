package hse.programmieren.block8.cheatsheet;

import java.util.Objects;

// region station
public class Station implements Comparable<Station> {
    private final String name;
    private final double frequency;

    public Station(String name, double frequency) {
        this.name = name;
        this.frequency = frequency;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Station s
                && name.equals(s.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public int compareTo(Station other) { // für sort
        return Double.compare(
                frequency, other.frequency);
    }
}
// endregion
