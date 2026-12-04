package shop.filter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FilterTest {

    @Test
    public void testBeginStringFilter() {
        String str = "Мама мыла раму";
        assertTrue(new BeginStringFilter("Мама").apply(str));
        assertFalse(new BeginStringFilter("мыла").apply(str));
    }

    @Test
    public void testEndStringFilter() {
        assertTrue(new EndStringFilter("раму").apply("Мама мыла раму"));
        assertFalse(new EndStringFilter("мыла").apply("Мама мыла раму"));
    }

    @Test
    public void testContainsStringFilter() {
        assertTrue(new ContainsStringFilter("мыла").apply("Мама мыла раму"));
        assertFalse(new ContainsStringFilter("Папа").apply("Мама мыла раму"));
    }
}
