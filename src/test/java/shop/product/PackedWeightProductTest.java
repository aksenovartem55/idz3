package shop.product;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PackedWeightProductTest {

    @Test
    public void testLooseCandies() {
        Pack bag = new Pack("Пакет", 0.1);
        PackedWeightProduct packed = new PackedWeightProduct("Мишка косолапый", "Конфеты на развес", 2, bag);
        assertEquals(2.0, packed.getNetto(), 0.0001);
        assertEquals(2.1, packed.getBrutto(), 0.0001);
    }

    @Test
    public void testPackedWeightIsWeightProduct() {
        PackedWeightProduct packed = new PackedWeightProduct(
                "Мишка косолапый", "Конфеты на развес", 2, new Pack("Пакет", 0.1));
        WeightProduct product = packed;
        assertEquals("Мишка косолапый", product.getName());
        assertEquals("Конфеты на развес", product.getDescription());
    }

    @Test
    public void testPackedWeightIsPackedProduct() {
        PackedProduct packed = new PackedWeightProduct(
                "Мишка косолапый", "Конфеты на развес", 2, new Pack("Пакет", 0.1));
        assertEquals("Мишка косолапый", packed.getName());
        assertEquals(2.1, packed.getBrutto(), 0.0001);
    }
}
