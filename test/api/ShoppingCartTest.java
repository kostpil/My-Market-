package api;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ShoppingCartTest {

    @Test
    void testAddProduct() {
        ShoppingCart cart = new ShoppingCart();
        Product product = new Product("Μήλα", "Φρέσκα μήλα", "Φρέσκα τρόφιμα", "Φρούτα", 2.5, 100);

        cart.addProduct(product, 2);

        assertTrue(cart.getCart().containsKey(product));
        assertEquals(2, cart.getCart().get(product));
    }

    @Test
    void testAddInvalidQuantity() {
        ShoppingCart cart = new ShoppingCart();
        Product product = new Product("Μήλα", "Φρέσκα μήλα", "Φρέσκα τρόφιμα", "Φρούτα", 2.5, 100);

        cart.addProduct(product, -1);

        assertFalse(cart.getCart().containsKey(product));
    }

    @Test
    void testUpdateProductQuantity() {
        ShoppingCart cart = new ShoppingCart();
        Product product = new Product("Μήλα", "Φρέσκα μήλα", "Φρέσκα τρόφιμα", "Φρούτα", 2.5, 100);

        cart.addProduct(product, 2);
        cart.updateProductQuantity(product, 5);

        assertEquals(5, cart.getCart().get(product));
    }

    @Test
    void testUpdateProductQuantityNotInCart() {
        ShoppingCart cart = new ShoppingCart();
        Product product = new Product("Μήλα", "Φρέσκα μήλα", "Φρέσκα τρόφιμα", "Φρούτα", 2.5, 100);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> cart.updateProductQuantity(product, 5));
        assertEquals("Δεν βρέθηκε το προιόν", exception.getMessage());
    }

    @Test
    void testCalculateTotalCost() {
        ShoppingCart cart = new ShoppingCart();
        Product product1 = new Product("Μήλα", "Φρέσκα μήλα", "Φρέσκα τρόφιμα", "Φρούτα", 2.5, 100);
        Product product2 = new Product("Γάλα", "Φρέσκο γάλα", "Προϊόντα ψυγείου", "Γάλα", 1.5, 50);

        cart.addProduct(product1, 2);
        cart.addProduct(product2, 3);

        double totalCost = cart.calculateTotalCost();
        assertEquals(8.0, totalCost);
    }

    @Test
    void testInformation() {
        ShoppingCart cart = new ShoppingCart();
        Product product1 = new Product("Μήλα", "Φρέσκα μήλα", "Φρέσκα τρόφιμα", "Φρούτα", 2.5, 100);
        Product product2 = new Product("Γάλα", "Φρέσκο γάλα", "Προϊόντα ψυγείου", "Γάλα", 1.5, 50);

        cart.addProduct(product1, 2);
        cart.addProduct(product2, 3);

        List<String> info = cart.Information();
        assertEquals(2, info.size());
        assertEquals("Προιόν: Μήλα, Ποσότητα: 2.0, Κόστος: 5.0 €", info.get(0));
        assertEquals("Προιόν: Γάλα, Ποσότητα: 3.0, Κόστος: 4.5 €", info.get(1));
    }

    @Test
    void testDeleteProduct() {
        ShoppingCart cart = new ShoppingCart();
        Product product = new Product("Μήλα", "Φρέσκα μήλα", "Φρέσκα τρόφιμα", "Φρούτα", 2.5, 100);

        cart.addProduct(product, 2);
        cart.deleteProduct(product);

        assertFalse(cart.getCart().containsKey(product));
    }

    @Test
    void testCheckoutEmptyCart() {
        ShoppingCart cart = new ShoppingCart();

        cart.checkout();
        assertTrue(cart.getCart().isEmpty());
    }
}
