package shop.product;

import shop.filter.Filter;

public class ProductService {

    public int countByFilter(Batch batch, Filter filter) {
        int count = 0;
        for (PackedProduct item : batch.getItems()) {
            if (filter.apply(item.getName())) {
                count++;
            }
        }
        return count;
    }
}
