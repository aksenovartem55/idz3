package shop.product;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Batch {
    private String description;
    private List<PackedProduct> items;

    public Batch(PackedProduct... items) {
        this("", items);
    }

    public Batch(String description, PackedProduct... items) {
        this.description = description;
        this.items = new ArrayList<>();
        for (PackedProduct item : items) {
            this.items.add(item);
        }
    }

    public String getDescription() {
        return description;
    }

    public List<PackedProduct> getItems() {
        return new ArrayList<>(items);
    }

    public double getMass() {
        double sum = 0;
        for (PackedProduct item : items) {
            sum += item.getBrutto();
        }
        return sum;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Batch batch = (Batch) o;
        return Objects.equals(description, batch.description) && Objects.equals(items, batch.items);
    }

    @Override
    public int hashCode() {
        return Objects.hash(description, items);
    }

    @Override
    public String toString() {
        return "Batch{description='" + description + "', items=" + items + "}";
    }
}
