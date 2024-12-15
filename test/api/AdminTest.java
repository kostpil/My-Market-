package api;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

class AdminTest {

    private Admin admin;
    private Map<String, List<Product>> productMap;

    @BeforeEach
    void setUp() {
        productMap = new HashMap<>();
        admin = new Admin("admin123", "password123", "Admin", productMap);

        // Προσθήκη προϊόντων για δοκιμές
        Product product1 = new Product("Γάλα", "Φρέσκο γάλα", "Προϊόντα ψυγείου", "Γάλα", 1.5, 20);
        Product product2 = new Product("Τυρί", "Τυρί φέτα", "Προϊόντα ψυγείου", "Τυριά", 4.0, 15);

        productMap.putIfAbsent("Προϊόντα ψυγείου", new ArrayList<>(Arrays.asList(product1, product2)));
    }

    @Test
    void testEnterProduct() {
        Product newProduct = new Product("Γιαούρτι", "Κατσικίσιο γιαούρτι", "Προϊόντα ψυγείου", "Γιαούρτια", 2.0, 30);
        admin.EnterProduct(newProduct);

        // Ελέγχουμε ότι το προϊόν προστέθηκε στην κατηγορία
        assertTrue(productMap.containsKey("Προϊόντα ψυγείου"));
        assertTrue(productMap.get("Προϊόντα ψυγείου").contains(newProduct));
    }

    @Test
    void testEditProduct() {
        Product updatedProduct = new Product("Γάλα", "Φρέσκο γάλα Updated", "Προϊόντα ψυγείου", "Γάλα", 1.8, 25);
        admin.EditProduct("Προϊόντα ψυγείου", "Γάλα", updatedProduct);

        List<Product> products = productMap.get("Προϊόντα ψυγείου");
        assertNotNull(products);
        assertTrue(products.contains(updatedProduct));
    }

    @Test
    void testSearchProducts() {
        Product newProduct = new Product("Γιαούρτι", "Κατσικίσιο γιαούρτι", "Προϊόντα ψυγείου", "Γιαούρτια", 2.0, 30);
        admin.EnterProduct(newProduct);
        List<Product> results = admin.searchProducts("Γιαούρτι", "Προϊόντα ψυγείου");

        // Ελέγχουμε ότι επέστρεψε το σωστό προϊόν
        assertEquals(1, results.size());
        assertEquals("Γιαούρτι", results.get(0).getTitle());
        assertEquals("Προϊόντα ψυγείου", results.get(0).getCategory());
    }

    @Test
    void testOutOfStockProducts() {
        // Προσθήκη προϊόντος χωρίς απόθεμα
        Product outOfStockProduct = new Product("Μήλο", "Κόκκινο", "Φρέσκα τρόφιμα", "Φρούτα", 0.5, 0);
        productMap.putIfAbsent("Φρέσκα τρόφιμα", new ArrayList<>(Collections.singletonList(outOfStockProduct)));

        List<Product> outOfStock = admin.OutOfStockProducts();

        // Ελέγχουμε ότι επέστρεψε το προϊόν χωρίς απόθεμα
        assertEquals(1, outOfStock.size());
        assertEquals("Μήλο", outOfStock.get(0).getTitle());
    }

    @Test
    void testMostOrderedProducts() {
        // Δημιουργία προϊόντων
        Product product1 = new Product("Γάλα", "Πλήρες Γάλα", "Προϊόντα ψυγείου", "Γάλα", 1.5, 50);
        Product product2 = new Product("Τυρί", "Φέτα", "Προϊόντα ψυγείου", "Τυριά", 7.5, 30);

        // Δημιουργία καλαθιών αγορών
        ShoppingCart cart1 = new ShoppingCart();
        cart1.addProduct(product1, 5);
        cart1.addProduct(product2, 3);

        ShoppingCart cart2 = new ShoppingCart();
        cart2.addProduct(product1, 2);

        // Δημιουργία ιστορικού παραγγελιών
        OrderHistory orderHistory = new OrderHistory();
        orderHistory.addOrder(cart1);
        orderHistory.addOrder(cart2);

        // Δημιουργία Admin με άδειο product map
        Admin admin = new Admin("admin", "password", "Admin", new HashMap<>());

        // Υπολογισμός πιο δημοφιλών προϊόντων
        Map<Product, Integer> mostOrdered = admin.MostOrderedProducts(OrderHistory.getOrders());

        // Επαλήθευση αποτελεσμάτων
        assertEquals(2, mostOrdered.size());
        assertEquals(7, mostOrdered.get(product1)); // Το Γάλα παραγγέλθηκε 7 φορές
        assertEquals(3, mostOrdered.get(product2)); // Το Τυρί παραγγέλθηκε 3 φορές
    }


}
