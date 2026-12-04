package shop.product;

import shop.filter.BeginStringFilter;
import shop.filter.ContainsStringFilter;
import shop.filter.EndStringFilter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProductServiceTest {

    private Batch makeBatch() {
        Pack box = new Pack("Коробка", 0.1);
        PackedPieceProduct snickers = new PackedPieceProduct(
                new PieceProduct("Сникерс", "Батончик с арахисом", 0.05), 10, box);
        PackedPieceProduct snickersMax = new PackedPieceProduct(
                new PieceProduct("Сникерс Макс", "Большой батончик", 0.08), 10, box);
        PackedPieceProduct mars = new PackedPieceProduct(
                new PieceProduct("Марс", "Батончик с нугой", 0.05), 10, box);
        PackedPieceProduct twix = new PackedPieceProduct(
                new PieceProduct("Твикс", "Печенье с карамелью", 0.04), 10, box);
        return new Batch("Шоколадки", snickers, snickersMax, mars, twix);
    }

    @Test
    public void testCountSnickers() {
        ProductService service = new ProductService();
        assertEquals(2, service.countByFilter(makeBatch(), new BeginStringFilter("Сникерс")));
    }

    @Test
    public void testCountByEnd() {
        ProductService service = new ProductService();
        assertEquals(2, service.countByFilter(makeBatch(), new EndStringFilter("кс")));
    }

    @Test
    public void testCountByContains() {
        ProductService service = new ProductService();
        assertEquals(1, service.countByFilter(makeBatch(), new ContainsStringFilter("ар")));
        assertEquals(0, service.countByFilter(makeBatch(), new ContainsStringFilter("Баунти")));
    }
}
