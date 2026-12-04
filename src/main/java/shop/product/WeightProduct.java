package shop.product;

public class WeightProduct extends Product {

    public WeightProduct(String name, String description) {
        super(name, description);
    }

    @Override
    public String toString() {
        return "WeightProduct{name='" + getName() + "', description='" + getDescription() + "'}";
    }
}
