package pl.sborodziuk.javamarkt.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CartItemTest {

    @Test
    void constructorInitializesEffectivePriceToProductPrice() {
        CartItem item = new CartItem(new Product("P001", "Monitor", 799.99));

        assertAll(
                () -> assertEquals(799.99, item.getEffectivePrice()),
                () -> assertEquals(799.99, item.getBasePrice()));
    }

    @Test
    void sellableAccessorsDelegateToProduct() {
        CartItem item = new CartItem(new Product("P007", "Dock", 249.0));

        assertAll(
                () -> assertEquals("P007", item.getCode()),
                () -> assertEquals("Dock", item.getName()),
                () -> assertEquals(249.0, item.getEffectivePrice()));
    }

    @Test
    void setEffectivePriceAcceptsZero() {
        CartItem item = new CartItem(new Product("P005", "Promo item", 50.0));

        item.setEffectivePrice(0.0);

        assertAll(
                () -> assertEquals(0.0, item.getEffectivePrice()),
                () -> assertEquals(50.0, item.getBasePrice()));
    }

    @Test
    void setEffectivePriceRejectsNegativeValue() {
        CartItem item = new CartItem(new Product("P006", "Webcam", 300.0));

        assertThrows(IllegalArgumentException.class, () -> item.setEffectivePrice(-1.0));
        assertEquals(300.0, item.getEffectivePrice());
    }
}
