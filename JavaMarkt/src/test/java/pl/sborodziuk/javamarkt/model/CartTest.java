package pl.sborodziuk.javamarkt.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CartTest {

    @Test
    void newCartIsEmpty() {
        Cart cart = new Cart();

        assertEquals(0, cart.getSize());
        assertEquals(0, cart.getAllItems().length);
    }

    @Test
    void addProductIncrementsProductCount() {
        Cart cart = new Cart();

        cart.addProduct(new Product("P001", "Monitor", 799.99));
        cart.addProduct(new Product("P002", "Keyboard", 149.50));

        assertEquals(2, cart.getSize());
    }

    @Test
    void addProductAllowsDuplicateCodesAsSeparateItems() {
        Cart cart = new Cart();
        Product product = new Product("P002", "Keyboard", 149.50);

        cart.addProduct(product);
        cart.addProduct(product);

        assertAll(
                () -> assertEquals(2, cart.getSize()),
                () -> assertSame(product, cart.getAllItems()[0].getProduct()),
                () -> assertSame(product, cart.getAllItems()[1].getProduct()));
    }

    @Test
    void addProductResetsEffectivePricesOfExistingItems() {
        Cart cart = new Cart();
        Product product = new Product("P003", "Mouse", 100.0);
        cart.addProduct(product);
        cart.getAllItems()[0].setEffectivePrice(50.0);

        cart.addProduct(new Product("P004", "Keyboard", 149.50));

        assertEquals(100.0, cart.getAllItems()[0].getEffectivePrice());
    }

    @Test
    void addProductRejectsNullProduct() {
        Cart cart = new Cart();

        assertThrows(IllegalArgumentException.class, () -> cart.addProduct(null));

        assertEquals(0, cart.getSize());
    }

    @Test
    void addProductSupportsZeroPriceProduct() {
        Cart cart = new Cart();
        Product product = new Product("P040", "Gratis", 0.0);

        cart.addProduct(product);
        int sizeAfterAdd = cart.getSize();
        double effectivePrice = cart.getAllItems()[0].getEffectivePrice();
        double basePrice = cart.getAllItems()[0].getBasePrice();
        Product removed = cart.removeProduct("P040");

        assertAll(
                () -> assertEquals(1, sizeAfterAdd),
                () -> assertEquals(0.0, effectivePrice),
                () -> assertEquals(0.0, basePrice),
                () -> assertSame(product, removed),
                () -> assertEquals(0, cart.getSize()));
    }

    @Test
    void getAllItemsSnapshotIsIsolatedFromCart() {
        Cart cart = new Cart();
        Product first = new Product("P041", "Monitor", 799.99);
        cart.addProduct(first);

        CartItem[] snapshot = cart.getAllItems();
        snapshot[0] = null;
        cart.addProduct(new Product("P042", "Keyboard", 149.50));

        assertAll(
                () -> assertEquals(1, snapshot.length),
                () -> assertNull(snapshot[0]),
                () -> assertEquals(2, cart.getSize()),
                () -> assertSame(first, cart.getAllItems()[0].getProduct()));
    }

    @Test
    void getAllItemsSnapshotUnaffectedByRemoveProduct() {
        Cart cart = new Cart();
        Product first = new Product("P043", "Monitor", 799.99);
        Product second = new Product("P044", "Keyboard", 149.50);
        cart.addProduct(first);
        cart.addProduct(second);

        CartItem[] snapshot = cart.getAllItems();
        cart.removeProduct("P043");

        assertAll(
                () -> assertEquals(2, snapshot.length),
                () -> assertSame(first, snapshot[0].getProduct()),
                () -> assertSame(second, snapshot[1].getProduct()),
                () -> assertEquals(1, cart.getSize()),
                () -> assertSame(second, cart.getAllItems()[0].getProduct()));
    }

    @Test
    void recalculateResetsEffectivePriceToBasePriceForAllProducts() {
        Cart cart = new Cart();
        Product product = new Product("P004", "Headphones", 200.0);
        Product product2 = new Product("P005", "Webcam", 300.0);
        cart.addProduct(product);
        cart.addProduct(product2);

        cart.getAllItems()[0].setEffectivePrice(99.0);
        cart.getAllItems()[1].setEffectivePrice(1.0);
        cart.recalculate();

        assertAll(
                () -> assertEquals(200.0, cart.getAllItems()[0].getEffectivePrice()),
                () -> assertEquals(300.0, cart.getAllItems()[1].getEffectivePrice()));
    }

    @Test
    void recalculateSetsEffectivePriceBackToBasePrice() {
        Cart cart = new Cart();
        Product product = new Product("P006", "USB hub", 80.0);
        cart.addProduct(product);

        cart.recalculate();

        assertAll(
                () -> assertEquals(80.0, cart.getAllItems()[0].getEffectivePrice()),
                () -> assertEquals(80.0, cart.getAllItems()[0].getBasePrice()));
    }

    @Test
    void recalculateOnEmptyCartDoesNotThrow() {
        Cart cart = new Cart();

        assertDoesNotThrow(cart::recalculate);
    }

    @Test
    void removeProductReturnsAndRemovesTheOnlyItem() {
        Cart cart = new Cart();
        Product product = new Product("P010", "Monitor", 799.99);
        cart.addProduct(product);

        Product removed = cart.removeProduct("P010");

        assertAll(
                () -> assertSame(product, removed),
                () -> assertEquals(0, cart.getSize()),
                () -> assertEquals(0, cart.getAllItems().length));
    }

    @Test
    void removeProductRemovesFirstItemAndKeepsOrder() {
        Cart cart = new Cart();
        Product first = new Product("P011", "Monitor", 799.99);
        Product second = new Product("P012", "Keyboard", 149.50);
        Product third = new Product("P013", "Mouse", 100.0);
        cart.addProduct(first);
        cart.addProduct(second);
        cart.addProduct(third);

        Product removed = cart.removeProduct("P011");

        assertAll(
                () -> assertSame(first, removed),
                () -> assertEquals(2, cart.getSize()),
                () -> assertSame(second, cart.getAllItems()[0].getProduct()),
                () -> assertSame(third, cart.getAllItems()[1].getProduct()));
    }

    @Test
    void removeProductRemovesMiddleItemAndKeepsOrder() {
        Cart cart = new Cart();
        Product first = new Product("P023", "Monitor", 799.99);
        Product middle = new Product("P024", "Keyboard", 149.50);
        Product last = new Product("P025", "Mouse", 100.0);
        cart.addProduct(first);
        cart.addProduct(middle);
        cart.addProduct(last);

        Product removed = cart.removeProduct("P024");

        assertAll(
                () -> assertSame(middle, removed),
                () -> assertEquals(2, cart.getSize()),
                () -> assertSame(first, cart.getAllItems()[0].getProduct()),
                () -> assertSame(last, cart.getAllItems()[1].getProduct()));
    }

    @Test
    void removeProductRemovesLastItemAndKeepsOrder() {
        Cart cart = new Cart();
        Product first = new Product("P026", "Monitor", 799.99);
        Product last = new Product("P027", "Keyboard", 149.50);
        cart.addProduct(first);
        cart.addProduct(last);

        Product removed = cart.removeProduct("P027");

        assertAll(
                () -> assertSame(last, removed),
                () -> assertEquals(1, cart.getSize()),
                () -> assertSame(first, cart.getAllItems()[0].getProduct()));
    }

    @Test
    void removeProductRemovesFirstMatchAmongDuplicatesAndKeepsOrder() {
        Cart cart = new Cart();
        Product firstMatch = new Product("P015", "Monitor A", 799.99);
        Product secondMatch = new Product("P015", "Monitor B", 899.99);
        Product other = new Product("P016", "Keyboard", 149.50);
        cart.addProduct(firstMatch);
        cart.addProduct(secondMatch);
        cart.addProduct(other);

        Product removed = cart.removeProduct("P015");

        assertAll(
                () -> assertSame(firstMatch, removed),
                () -> assertEquals(2, cart.getSize()),
                () -> assertSame(secondMatch, cart.getAllItems()[0].getProduct()),
                () -> assertSame(other, cart.getAllItems()[1].getProduct()));
    }

    @Test
    void removeProductReturnsNullForUnknownCode() {
        Cart cart = new Cart();
        cart.addProduct(new Product("P017", "Monitor", 799.99));

        assertNull(cart.removeProduct("P018"));

        assertEquals(1, cart.getSize());
    }

    @Test
    void removeProductReturnsNullOnEmptyCart() {
        Cart cart = new Cart();

        assertNull(cart.removeProduct("P019"));
    }

    @Test
    void removeProductRejectsNullOrBlankCode() {
        Cart cart = new Cart();
        cart.addProduct(new Product("P020", "Monitor", 799.99));

        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> cart.removeProduct(null)),
                () -> assertThrows(IllegalArgumentException.class, () -> cart.removeProduct("")),
                () -> assertThrows(IllegalArgumentException.class, () -> cart.removeProduct("   ")),
                () -> assertEquals(1, cart.getSize(), "Rejected removals must not touch the cart"));
    }

    @Test
    void removeProductRecalculatesEffectivePricesOfRemainingItems() {
        Cart cart = new Cart();
        Product kept = new Product("P021", "Monitor", 799.99);
        Product dropped = new Product("P022", "Keyboard", 149.50);
        cart.addProduct(kept);
        cart.addProduct(dropped);
        cart.getAllItems()[0].setEffectivePrice(50.0);

        cart.removeProduct("P022");

        assertEquals(799.99, cart.getAllItems()[0].getEffectivePrice());
    }

    @Test
    void containsReturnsTrueForPresentCode() {
        Cart cart = new Cart();
        cart.addProduct(new Product("P030", "Monitor", 799.99));
        cart.addProduct(new Product("P031", "Keyboard", 149.50));

        assertAll(
                () -> assertTrue(cart.contains("P030")),
                () -> assertTrue(cart.contains("P031")));
    }

    @Test
    void containsReturnsFalseForAbsentCode() {
        Cart cart = new Cart();
        cart.addProduct(new Product("P032", "Monitor", 799.99));

        assertFalse(cart.contains("P033"));
    }

    @Test
    void containsReturnsFalseAfterProductRemoved() {
        Cart cart = new Cart();
        cart.addProduct(new Product("P035", "Monitor", 799.99));

        boolean presentBeforeRemoval = cart.contains("P035");
        cart.removeProduct("P035");

        assertAll(
                () -> assertTrue(presentBeforeRemoval),
                () -> assertFalse(cart.contains("P035")));
    }

    @Test
    void containsReturnsFalseOnEmptyCart() {
        Cart cart = new Cart();

        assertFalse(cart.contains("P034"));
    }
}
