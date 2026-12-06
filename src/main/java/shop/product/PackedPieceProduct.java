package shop.product;

import java.util.Objects;

public class PackedPieceProduct extends PieceProduct implements PackedProduct {
    private int count;
    private Pack pack;

    public PackedPieceProduct(String name, String description, double weight, int count, Pack pack) {
        super(name, description, weight);
        this.count = count;
        this.pack = pack;
    }

    public int getCount() {
        return count;
    }

    public Pack getPack() {
        return pack;
    }

    @Override
    public double getNetto() {
        return super.getWeight() * count;
    }

    @Override
    public double getBrutto() {
        return getNetto() + pack.getMass();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        PackedPieceProduct that = (PackedPieceProduct) o;
        return count == that.count && Objects.equals(pack, that.pack);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), count, pack);
    }

    @Override
    public String toString() {
        return "PackedPieceProduct{" +
                "name='" + getName() + '\'' +
                ", description='" + getDescription() + '\'' +
                ", weight=" + getWeight() +
                ", count=" + count +
                ", pack=" + pack +
                '}';
    }
}
