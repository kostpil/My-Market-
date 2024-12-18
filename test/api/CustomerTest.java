package api;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

public class CustomerTest {

    private Customer customer;
    private Map<String, List<Product>> productCatalog;

    @BeforeEach
    public void setUp() {
        // Δημιουργία δοκιμαστικού productCatalog
        productCatalog = new HashMap<>();
        List<Product> fruits = new ArrayList<>();
        fruits.add(new Product("Μήλα", "Φρέσκα μήλα", "Φρούτα", "Μήλα", 2.00, 50));
        fruits.add(new Product("Πορτοκάλια", "Φρέσκα πορτοκάλια", "Φρούτα", "Πορτοκάλια", 1.50, 40));
        productCatalog.put("Φρούτα", fruits);

        customer = new Customer("testUser", "password", "Customer");
        // Ανάθεση του καταλόγου προϊόντων
        customer.productCatalog = productCatalog;
    }

    @Test
    public void testSearchProduct() {
        List<Product> results = customer.searchProducts("Μήλα", "Φρούτα");

        // Έλεγχοι
        assertEquals(1, results.size(), "Πρέπει να βρεθεί ένα προϊόν με τίτλο 'Μήλα'.");
        assertEquals("Μήλα", results.get(0).getTitle(), "Ο τίτλος του προϊόντος πρέπει να είναι 'Μήλα'.");
    }//ΞΑΝΑΔΕΣ

    @Test
    public void testAddToCart() {
        Product product = productCatalog.get("Φρούτα").get(0); // Παίρνουμε το πρώτο προϊόν
        customer.addToCart(product, 3.0);

        ShoppingCart cart = customer.getCart();
        assertTrue(cart.getCart().containsKey(product), "Το προϊόν πρέπει να προστεθεί στο καλάθι.");
        assertEquals(3.0, cart.getCart().get(product), "Η ποσότητα στο καλάθι πρέπει να είναι 3.0.");
    }

    @Test
    public void testUpdateCart() {
        Product product = productCatalog.get("Φρούτα").get(0); // Παίρνουμε το πρώτο προϊόν
        customer.addToCart(product, 2.0);

        customer.updateCart(product, 5.0);
        ShoppingCart cart = customer.getCart();
        assertEquals(5.0, cart.getCart().get(product), "Η ποσότητα πρέπει να ενημερωθεί σε 5.0.");
    }

    @Test
    public void testRemoveFromCart() {
        Product product = productCatalog.get("Φρούτα").get(0); // Παίρνουμε το πρώτο προϊόν
        customer.addToCart(product, 3.0);

        customer.removeFromCart(product);
        ShoppingCart cart = customer.getCart();
        assertFalse(cart.getCart().containsKey(product), "Το προϊόν πρέπει να αφαιρεθεί από το καλάθι.");
    }

    @Test
    public void testCheckout() {
        Product product = productCatalog.get("Φρούτα").get(0); // Παίρνουμε το πρώτο προϊόν
        customer.addToCart(product, 2.0);

        customer.checkout();

        ShoppingCart cart = customer.getCart();
        assertTrue(cart.getCart().isEmpty(), "Το καλάθι πρέπει να είναι κενό μετά το checkout.");

        // Έλεγχος του ιστορικού παραγγελιών
        OrderHistory orderHistory = new OrderHistory();
        orderHistory.addOrder(cart);
        assertEquals(1, OrderHistory.getOrders().size(), "Το ιστορικό πρέπει να περιέχει μία παραγγελία.");
    }

    @Test
    public void testViewOrderHistory() {
        Product product = productCatalog.get("Φρούτα").get(0); // Παίρνουμε το πρώτο προϊόν
        customer.addToCart(product, 2.0);
        customer.checkout();

        // Καταγραφή στο ιστορικό και έλεγχος προβολής
        customer.viewOrderHistory();
        assertDoesNotThrow(() -> customer.viewOrderHistory(), "Η προβολή του ιστορικού παραγγελιών δεν πρέπει να πετάει εξαίρεση.");
    }
}
