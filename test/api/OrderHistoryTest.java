package api;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class OrderHistoryTest {
    private OrderHistory orderHistory;
    private ShoppingCart cart1;
    private ShoppingCart cart2;
    private Product product1;
    private Product product2;

    @BeforeEach
    public void setUp() {
        orderHistory = new OrderHistory();
        cart1 = new ShoppingCart();
        cart2 = new ShoppingCart();

        // Δημιουργία προϊόντων
        product1 = new Product("Μήλα", "Κόκκινα μήλα", "Φρούτα", "Εσπεριδοειδή", 2.0, 100);
        product2 = new Product("Πορτοκάλια", "Φρέσκα πορτοκάλια", "Φρούτα", "Εσπεριδοειδή", 1.5, 50);

        // Γεμίζουμε το πρώτο καλάθι
        cart1.addProduct(product1, 3.0); // 3x2.0 = 6.0
        cart1.addProduct(product2, 2.0); // 2x1.5 = 3.0

        // Γεμίζουμε το δεύτερο καλάθι
        cart2.addProduct(product1, 1.0); // 1x2.0 = 2.0
    }

    @Test
    public void testAddOrder() {
        orderHistory.addOrder(cart1); // Προσθήκη παραγγελίας στο ιστορικό
        List<ShoppingCart> orders = OrderHistory.getOrders();
        assertEquals(1, orders.size());
        assertEquals(cart1, orders.get(0));
    }

    @Test
    public void testViewOrdersEmpty() {
        String result = orderHistory.viewOrders(); // Όταν δεν υπάρχουν παραγγελίες
        assertEquals("Δεν υπάρχουν παραγγελίες.", result);
    }

    @Test
    public void testViewOrdersWithOrders() {
        orderHistory.addOrder(cart1);
        orderHistory.addOrder(cart2);

        String result = orderHistory.viewOrders();

        // Έλεγχος για τη μορφή της εξόδου
        assertTrue(result.contains("Παραγγελία #1"));
        assertTrue(result.contains("Παραγγελία #2"));
        assertTrue(result.contains("Μήλα - Ποσότητα: 3.0 - Κόστος: 6.0€"));
        assertTrue(result.contains("Συνολικό Κόστος: 9.0€")); // 6.0 + 3.0 για το πρώτο καλάθι
    }

    @Test
    public void testToStringEmptyHistory() {
        String result = orderHistory.toString(); // Όταν το ιστορικό είναι άδειο
        assertEquals("Δεν υπάρχουν παραγγελίες στο ιστορικό.", result);
    }

    @Test
    public void testToStringWithOrders() {
        orderHistory.addOrder(cart1);
        String result = orderHistory.toString();

        // Έλεγχος για τη μορφή της εξόδου
        assertTrue(result.contains("Ιστορικό Παραγγελιών:"));
        assertTrue(result.contains("Παραγγελία #1:"));
        assertTrue(result.contains("Ημερομηνία Παραγγελίας: Άγνωστη")); // Δεδομένου ότι δεν έχει οριστεί ημερομηνία
        assertTrue(result.contains(cart1.toString()));
    }

    @Test
    public void testGetOrders() {
        orderHistory.addOrder(cart1);
        orderHistory.addOrder(cart2);

        List<ShoppingCart> orders = OrderHistory.getOrders();

        assertEquals(2, orders.size());
        assertEquals(cart1, orders.get(0));
        assertEquals(cart2, orders.get(1));
    }
}
