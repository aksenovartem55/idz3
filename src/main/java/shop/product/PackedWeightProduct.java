package shop.product;

import java.util.Objects;

public class PackedWeightProduct extends WeightProduct implements PackedProduct {
    private double mass;
    private Pack pack;

    public PackedWeightProduct(String name, String description, double mass, Pack pack) {
        super(name, description);
        this.mass = mass;
        this.pack = pack;
    }

    public double getMass() {
        return mass;
    }

    public Pack getPack() {
        return pack;
    }

    @Override
    public double getNetto() {
        return mass;
    }

    @Override
    public double getBrutto() {
        return mass + pack.getMass();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        PackedWeightProduct that = (PackedWeightProduct) o;
        return Double.compare(mass, that.mass) == 0 && Objects.equals(pack, that.pack);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), mass, pack);
    }

    @Override
    public String toString() {
        return "PackedWeightProduct{" +
                "name='" + getName() + '\'' +
                ", description='" + getDescription() + '\'' +
                ", mass=" + mass +
                ", pack=" + pack +
                '}';
    }
}
