package api;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ShoppingCartTest {
    private ShoppingCart shoppingCart;
    private Product product1;
    private Product product2;

    @BeforeEach
    public void setUp() {
        shoppingCart = new ShoppingCart();

        // Δημιουργία προϊόντων
        product1 = new Product("Μήλα", "Κόκκινα μήλα", "Φρούτα", "Εσπεριδοειδή", 2.0, 100);
        product2 = new Product("Πορτοκάλια", "Φρέσκα πορτοκάλια", "Φρούτα", "Εσπεριδοειδή", 1.5, 50);
    }

    @Test
    public void testAddProduct() {
        shoppingCart.addProduct(product1, 3.0); // Προσθήκη προϊόντος με ποσότητα
        assertEquals(3.0, shoppingCart.getCart().get(product1));
        assertEquals(100.0, product1.getQuantity()); // Μείωση αποθέματος προϊόντος γίνεται στο checkout
    }

    @Test
    public void testAddProductNegativeQuantity() {
        shoppingCart.addProduct(product1, -5.0); // Απόπειρα προσθήκης αρνητικής ποσότητας
        assertFalse(shoppingCart.getCart().containsKey(product1)); // Δεν προστίθεται στο καλάθι
    }

    @Test
    public void testUpdateProductQuantity() {
        shoppingCart.addProduct(product1, 5.0); // Αρχική προσθήκη
        shoppingCart.updateProductQuantity(product1, 10.0); // Ενημέρωση ποσότητας

        assertEquals(10.0, shoppingCart.getCart().get(product1)); // Ενημερωμένη ποσότητα
        assertEquals(95.0, product1.getQuantity()); // Ενημέρωση αποθέματος
    }

    @Test
    public void testUpdateProductQuantityInvalidProduct() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            shoppingCart.updateProductQuantity(product2, 10.0); // Το προϊόν δεν είναι ήδη στο καλάθι
        });

        assertEquals("Δεν βρέθηκε το προιόν", exception.getMessage());
    }

    @Test
    public void testDeleteProduct() {
        shoppingCart.addProduct(product1, 3.0);
        shoppingCart.deleteProduct(product1); // Διαγραφή προϊόντος από το καλάθι

        assertFalse(shoppingCart.getCart().containsKey(product1)); // Το προϊόν έχει διαγραφεί
    }

    @Test
    public void testCalculateTotalCost() {
        shoppingCart.addProduct(product1, 2.0); // 2x2.0 = 4.0
        shoppingCart.addProduct(product2, 3.0); // 3x1.5 = 4.5

        double totalCost = shoppingCart.calculateTotalCost();
        assertEquals(8.5, totalCost); // Συνολικό κόστος
    }

    @Test
    public void testClearCart() {
        shoppingCart.addProduct(product1, 3.0);
        shoppingCart.addProduct(product2, 2.0);
        shoppingCart.clear(); // Εκκαθάριση καλαθιού

        assertTrue(shoppingCart.getCart().isEmpty()); // Το καλάθι πρέπει να είναι άδειο
    }

    @Test
    public void testGetCartDetails() {
        shoppingCart.addProduct(product1, 2.0); // 2x2.0 = 4.0
        shoppingCart.addProduct(product2, 3.0); // 3x1.5 = 4.5

        List<String> details = shoppingCart.getCartDetails();
        assertEquals(2, details.size()); // Δύο στοιχεία στο καλάθι
        assertTrue(details.get(0).contains("Μήλα"));
        assertTrue(details.get(1).contains("Πορτοκάλια"));
    }

    @Test
    public void testCheckoutEmptyCart() {
        shoppingCart.checkout(); // Απόπειρα ολοκλήρωσης παραγγελίας με άδειο καλάθι
        assertTrue(shoppingCart.getCart().isEmpty()); // Το καλάθι παραμένει άδειο
    }

    @Test
    public void testCheckout() {
        shoppingCart.addProduct(product1, 3.0);
        shoppingCart.addProduct(product2, 2.0);

        shoppingCart.checkout();

        assertTrue(shoppingCart.getCart().isEmpty()); // Το καλάθι αδειάζει μετά την ολοκλήρωση
        assertNotNull(shoppingCart.getOrderDate()); // Η ημερομηνία παραγγελίας έχει οριστεί
        assertEquals(97.0, product1.getQuantity()); // Ενημέρωση αποθέματος, 100-3 μήλα
        assertEquals(48.0, product2.getQuantity()); // 50-2 πορτοκάλια
    }

    @Test
    public void testSaveOrderToFile() {
        shoppingCart.addProduct(product1, 3.0); // 3x2.0 = 6.0
        shoppingCart.addProduct(product2, 2.0); // 2x1.5 = 3.0
        shoppingCart.checkout();

        String username = "testUser";
        shoppingCart.saveOrderToFile(username);

        // Έλεγχος εάν δημιουργήθηκε αρχείο
        String fileName = "order_history_" + username + ".txt";
        java.io.File file = new java.io.File(fileName);
        assertTrue(file.exists());
        file.delete(); // Καθαρισμός αρχείου μετά το test
    }
}
