package shop.product;

import java.util.Objects;

public class Pack {
    private String name;
    private double mass;

    public Pack(String name, double mass) {
        this.name = name;
        this.mass = mass;
    }

    public String getName() {
        return name;
    }

    public double getMass() {
        return mass;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Pack pack = (Pack) o;
        return Double.compare(mass, pack.mass) == 0 && Objects.equals(name, pack.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, mass);
    }

    @Override
    public String toString() {
        return "Pack{name='" + name + "', mass=" + mass + "}";
    }
}
