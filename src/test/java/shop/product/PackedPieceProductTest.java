package shop.product;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PackedPieceProductTest {

    @Test
    public void testSnickersBox() {
        Pack box = new Pack("Коробка", 0.2);
        PackedPieceProduct packed = new PackedPieceProduct("Сникерс", "Батончик с арахисом", 0.05, 20, box);
        assertEquals(1.0, packed.getNetto(), 0.0001);
        assertEquals(1.2, packed.getBrutto(), 0.0001);
    }

    @Test
    public void testOneBar() {
        PackedPieceProduct packed = new PackedPieceProduct(
                "Марс", "Батончик с нугой", 0.05, 1, new Pack("Обертка", 0.001));
        assertEquals(1, packed.getCount());
        assertEquals(0.051, packed.getBrutto(), 0.0001);
    }

    @Test
    public void testPackedPieceIsPieceProduct() {
        PackedPieceProduct packed = new PackedPieceProduct(
                "Сникерс", "Батончик с арахисом", 0.05, 20, new Pack("Коробка", 0.2));
        PieceProduct product = packed;
        assertEquals("Сникерс", product.getName());
        assertEquals(0.05, product.getWeight(), 0.0001);
    }

    @Test
    public void testPackedPieceIsPackedProduct() {
        PackedProduct packed = new PackedPieceProduct(
                "Сникерс", "Батончик с арахисом", 0.05, 20, new Pack("Коробка", 0.2));
        assertEquals("Сникерс", packed.getName());
        assertEquals(1.2, packed.getBrutto(), 0.0001);
    }
}
