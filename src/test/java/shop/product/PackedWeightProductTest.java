package shop.product;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PackedWeightProductTest {

    @Test
    public void testLooseCandies() {
        WeightProduct candies = new WeightProduct("Мишка косолапый", "Конфеты на развес");
        Pack bag = new Pack("Пакет", 0.1);
        PackedWeightProduct packed = new PackedWeightProduct(candies, 2, bag);
        assertEquals(2.0, packed.getNetto(), 0.0001);
        assertEquals(2.1, packed.getBrutto(), 0.0001);
    }
}
