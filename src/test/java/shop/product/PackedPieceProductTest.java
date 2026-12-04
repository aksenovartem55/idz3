package shop.product;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PackedPieceProductTest {

    @Test
    public void testSnickersBox() {
        PieceProduct snickers = new PieceProduct("Сникерс", "Батончик с арахисом", 0.05);
        Pack box = new Pack("Коробка", 0.2);
        PackedPieceProduct packed = new PackedPieceProduct(snickers, 20, box);
        assertEquals(1.0, packed.getNetto(), 0.0001);
        assertEquals(1.2, packed.getBrutto(), 0.0001);
    }

    @Test
    public void testOneBar() {
        PieceProduct mars = new PieceProduct("Марс", "Батончик с нугой", 0.05);
        PackedPieceProduct packed = new PackedPieceProduct(mars, 1, new Pack("Обертка", 0.001));
        assertEquals(1, packed.getCount());
        assertEquals(0.051, packed.getBrutto(), 0.0001);
    }
}
