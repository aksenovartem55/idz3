package shop.product;

import java.util.Objects;

public class PackedWeightProduct implements PackedProduct {
    private WeightProduct product;
    private double mass;
    private Pack pack;

    public PackedWeightProduct(WeightProduct product, double mass, Pack pack) {
        this.product = product;
        this.mass = mass;
        this.pack = pack;
    }

    public WeightProduct getProduct() {
        return product;
    }

    public double getMass() {
        return mass;
    }

    public Pack getPack() {
        return pack;
    }

    @Override
    public String getName() {
        return product.getName();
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
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PackedWeightProduct that = (PackedWeightProduct) o;
        return Double.compare(mass, that.mass) == 0
                && Objects.equals(product, that.product)
                && Objects.equals(pack, that.pack);
    }

    @Override
    public int hashCode() {
        return Objects.hash(product, mass, pack);
    }

    @Override
    public String toString() {
        return "PackedWeightProduct{product=" + product + ", mass=" + mass + ", pack=" + pack + "}";
    }
}
