package api;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class OrderHistoryTest {

    private OrderHistory orderHistory;
    private ShoppingCart cart1;
    private ShoppingCart cart2;

    @BeforeEach
    public void setUp() {
        orderHistory = new OrderHistory();
        cart1 = new ShoppingCart();
        cart2 = new ShoppingCart();

        // Προσθήκη προϊόντων στα καλάθια
        Product product1 = new Product("1", "Πορτοκάλια", "Φρέσκα πορτοκάλια", "Φρέσκα τρόφιμα", 1.50 , 10);
        Product product2 = new Product("2", "Μήλα", "Φρέσκα μήλα", "Φρέσκα τρόφιμα", 2.00, 5);

        cart1.addProduct(product1, 2); // 2 Πορτοκάλια
        cart2.addProduct(product2, 3); // 3 Μήλα
    }

    @Test
    public void testAddOrder() {
        orderHistory.addOrder(cart1);
        orderHistory.addOrder(cart2);

        List<ShoppingCart> orders = orderHistory.getOrders();
        assertEquals(2, orders.size(), "Το ιστορικό πρέπει να έχει 2 παραγγελίες.");
        assertEquals(cart1, orders.get(0), "Η πρώτη παραγγελία πρέπει να είναι το cart1.");
        assertEquals(cart2, orders.get(1), "Η δεύτερη παραγγελία πρέπει να είναι το cart2.");
    }

    @Test
    public void testViewOrdersWithNoOrders() {
        // Προσπαθούμε να εμφανίσουμε παραγγελίες χωρίς να έχουμε προσθέσει καμία
        assertDoesNotThrow(() -> orderHistory.viewOrders(), "Η μέθοδος πρέπει να εκτελείται χωρίς να πετάει εξαιρέσεις.");
    }

    @Test
    public void testViewOrders() {
        orderHistory.addOrder(cart1);
        orderHistory.addOrder(cart2);

        // Καταγράφουμε την έξοδο της μεθόδου
        orderHistory.viewOrders();
        // Δεν υπάρχει απευθείας έλεγχος στην console, αλλά μπορείς να δοκιμάσεις την μέθοδο με debug mode.
    }

    @Test
    public void testGetOrders() {
        orderHistory.addOrder(cart1);
        List<ShoppingCart> orders = orderHistory.getOrders();

        assertEquals(1, orders.size(), "Το ιστορικό πρέπει να έχει 1 παραγγελία.");
        assertEquals(cart1, orders.get(0), "Η παραγγελία πρέπει να είναι το cart1.");
    }

    @Test
    public void testToStringWithNoOrders() {
        String result = orderHistory.toString();
        assertEquals("No orders in history.", result, "Το μήνυμα πρέπει να είναι 'No orders in history.' όταν δεν υπάρχουν παραγγελίες.");
    }

    @Test
    public void testToStringWithOrders() {
        orderHistory.addOrder(cart1);
        orderHistory.addOrder(cart2);

        String result = orderHistory.toString();
        assertTrue(result.contains("Order History:"), "Η έξοδος πρέπει να περιέχει την επικεφαλίδα 'Order History:'.");
        assertTrue(result.contains("Order #1:"), "Η έξοδος πρέπει να περιέχει την παραγγελία #1.");
        assertTrue(result.contains("Order #2:"), "Η έξοδος πρέπει να περιέχει την παραγγελία #2.");
    }
}
