package shop.product;

import java.util.Objects;

public class PackedPieceProduct implements PackedProduct {
    private PieceProduct product;
    private int count;
    private Pack pack;

    public PackedPieceProduct(PieceProduct product, int count, Pack pack) {
        this.product = product;
        this.count = count;
        this.pack = pack;
    }

    public PieceProduct getProduct() {
        return product;
    }

    public int getCount() {
        return count;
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
        return product.getWeight() * count;
    }

    @Override
    public double getBrutto() {
        return getNetto() + pack.getMass();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PackedPieceProduct that = (PackedPieceProduct) o;
        return count == that.count
                && Objects.equals(product, that.product)
                && Objects.equals(pack, that.pack);
    }

    @Override
    public int hashCode() {
        return Objects.hash(product, count, pack);
    }

    @Override
    public String toString() {
        return "PackedPieceProduct{product=" + product + ", count=" + count + ", pack=" + pack + "}";
    }
}
