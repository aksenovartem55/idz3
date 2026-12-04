package shop.product;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BatchTest {

    @Test
    public void testBatchMass() {
        PackedPieceProduct snickers = new PackedPieceProduct(
                new PieceProduct("Сникерс", "Батончик с арахисом", 0.05), 20, new Pack("Коробка", 0.2));
        PackedPieceProduct mars = new PackedPieceProduct(
                new PieceProduct("Марс", "Батончик с нугой", 0.05), 10, new Pack("Коробка", 0.1));
        PackedWeightProduct candies = new PackedWeightProduct(
                new WeightProduct("Мишка косолапый", "Конфеты на развес"), 2, new Pack("Пакет", 0.1));
        Batch batch = new Batch("Сладости для магазина", snickers, mars, candies);
        assertEquals(3.9, batch.getMass(), 0.0001);
    }

    @Test
    public void testBatchWithoutDescription() {
        PackedPieceProduct snickers = new PackedPieceProduct(
                new PieceProduct("Сникерс", "Батончик с арахисом", 0.05), 20, new Pack("Коробка", 0.2));
        PackedPieceProduct mars = new PackedPieceProduct(
                new PieceProduct("Марс", "Батончик с нугой", 0.05), 10, new Pack("Коробка", 0.1));
        Batch batch = new Batch(snickers, mars);
        assertEquals(1.8, batch.getMass(), 0.0001);
    }

    @Test
    public void testEmptyBatch() {
        Batch batch = new Batch("Пустая партия");
        assertEquals(0, batch.getMass(), 0.0001);
    }
}
