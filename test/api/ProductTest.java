package api;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

    @Test
    void testSettersAndGetters() {
        Product product = new Product(
                "Μπανάνα",
                "Φρέσκα φρούτα",
                "Φρέσκα τρόφιμα",
                "Φρούτα",
                2.5,
                50.0
        );

        // Έλεγχος των getters
        assertEquals("Μπανάνα", product.getTitle());
        assertEquals("Φρέσκα φρούτα", product.getDescription());
        assertEquals("Φρέσκα τρόφιμα", product.getCategory());
        assertEquals("Φρούτα", product.getSubcategory());
        assertEquals(2.5, product.getPrice());
        assertEquals(50.0, product.getQuantity());

        // Έλεγχος των setters
        product.setTitle("Μήλο");
        product.setDescription("Γλυκά και φρέσκα μήλα");
        product.setCategory("Φρέσκα τρόφιμα");
        product.setSubcategory("Φρούτα");
        product.setPrice(3.0);

        assertEquals("Μήλο", product.getTitle());
        assertEquals("Γλυκά και φρέσκα μήλα", product.getDescription());
        assertEquals("Φρέσκα τρόφιμα", product.getCategory());
        assertEquals("Φρούτα", product.getSubcategory());
        assertEquals(3.0, product.getPrice());
    }

    @Test
    void testAvailability() {
        Product product = new Product(
                "Κατεψυγμένα λαχανικά",
                "Ποικιλία από λαχανικά",
                "Κατεψυγμένα τρόφιμα",
                "Κατεψυγμένα λαχανικά",
                5.0,
                20.0
        );

        assertTrue(product.isAvailable(10.0));
        assertFalse(product.isAvailable(25.0));
        assertFalse(product.isAvailable(-5.0));
    }

    @Test
    void testReduceQuantity() {
        Product product = new Product(
                "Κρέμα προσώπου",
                "Ενυδατική κρέμα για όλους τους τύπους δέρματος",
                "Καλλυντικά",
                "Κρέμες προσώπου",
                15.0,
                10.0
        );

        product.reduceQuantity(3.0);
        assertEquals(7.0, product.getQuantity());

        product.reduceQuantity(7.0);
        assertEquals(0.0, product.getQuantity());
    }

    @Test
    void testToString() {
        Product product = new Product(
                "Μπύρα",
                "Δροσιστική μπύρα lager",
                "Αλκοολούχα ποτά",
                "Μπύρα",
                1.5,
                100.0
        );

        String expected = "Product{title='Μπύρα', description='Δροσιστική μπύρα lager', category='Αλκοολούχα ποτά', subcategory='Μπύρα', price=1.5, quantity=100.0}";
        assertEquals(expected, product.toString());
    }
}
