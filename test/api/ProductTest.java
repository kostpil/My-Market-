package api;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

    @Test
    void testConstructorAndGetters() {
        Product product = new Product("Γάλα", "Φρέσκο γάλα", "Γαλακτοκομικά", "Προιόντα γάλατος", 1.5, 10.0);

        System.out.println("Τίτλος: " + product.getTitle());
        System.out.println("Περιγραφή: " + product.getDescription());
        System.out.println("Κατηγορία: " + product.getCategory());
        System.out.println("Υποκατηγορία: " + product.getSubcategory());
        System.out.println("Τιμή: " + product.getPrice());
        System.out.println("Ποσότητα: " + product.getQuantity());

        assertEquals("Γάλα", product.getTitle());
        assertEquals("Φρέσκο γάλα", product.getDescription());
        assertEquals("Γαλακτοκομικά", product.getCategory());
        assertEquals("Προιόντα γάλατος", product.getSubcategory());
        assertEquals(1.5, product.getPrice());
        assertEquals(10.0, product.getQuantity());
    }

    @Test
    void testSetters() {
        Product product = new Product("Γάλα", "Φρέσκο γάλα", "Γαλακτοκομικά", "Προιόντα γάλατος", 1.5, 10.0);

        product.setTitle("Τυρί");
        product.setDescription("Μουχλιασμένο τυρί");
        product.setCategory("Γαλακτοκομικό");
        product.setSubcategory("Προιόντα τυριού");
        product.setPrice(4.5);
        product.setQuantity(5.0);

        System.out.println("Νέος τίτλος: " + product.getTitle());
        System.out.println("Νέα περιγραφή: " + product.getDescription());
        System.out.println("Νέα κατηγορία: " + product.getCategory());
        System.out.println("Νέα υποκατηγορία: " + product.getSubcategory());
        System.out.println("Νέα τιμή: " + product.getPrice());
        System.out.println("Νέα ποσότητα: " + product.getQuantity());

        assertEquals("Τυρί", product.getTitle());
        assertEquals("Μουχλιασμένο τυρί", product.getDescription());
        assertEquals("Γαλακτοκομικό", product.getCategory());
        assertEquals("Προιόντα τυριού", product.getSubcategory());
        assertEquals(4.5, product.getPrice());
        assertEquals(5.0, product.getQuantity());
    }

    @Test
    void testIsAvailable() {
        Product product = new Product("Γάλα", "Φρέσκο γάλα", "Γαλακτοκομικά", "Προιόντα γάλατος", 1.5, 10.0);

        System.out.println("Είναι διαθέσιμη η ποσότητα 5.0: " + product.isAvailable(5.0));
        System.out.println("Είναι διαθέσιμη η ποσότητα 10.0: " + product.isAvailable(10.0));
        System.out.println("Είναι διαθέσιμη η ποσότητα 15.0: " + product.isAvailable(15.0));
        System.out.println("Είναι διαθέσιμη η ποσότητα 0: " + product.isAvailable(0));
        System.out.println("Είναι διαθέσιμη η ποσότητα -1.0: " + product.isAvailable(-1.0));

        assertTrue(product.isAvailable(5.0)); // Available quantity is sufficient
        assertTrue(product.isAvailable(10.0)); // Exactly the available quantity
        assertFalse(product.isAvailable(15.0)); // More than available quantity
        assertFalse(product.isAvailable(0)); // Zero requested quantity
        assertFalse(product.isAvailable(-1.0)); // Negative requested quantity
    }

    @Test
    void testReduceQuantity() {
        Product product = new Product("Γάλα", "Φρέσκο γάλα", "Γαλακτοκομικά", "Προιόντα γάλατος", 1.5, 10.0);

        product.reduceQuantity(3.0);
        System.out.println("Νέα ποσότητα μετά τη μείωση κατά 3.0: " + product.getQuantity());
        assertEquals(7.0, product.getQuantity()); // 10 - 3 = 7

        product.reduceQuantity(7.0);
        System.out.println("Νέα ποσότητα μετά τη μείωση κατά 7.0: " + product.getQuantity());
        assertEquals(0.0, product.getQuantity()); // 7 - 7 = 0

        // Check edge case: reducing by 0 should not change the quantity
        product.reduceQuantity(0);
        System.out.println("Ποσότητα μετά τη μείωση κατά 0: " + product.getQuantity());
        assertEquals(0.0, product.getQuantity());
    }

    @Test
    void testToString() {
        Product product = new Product("Γάλα", "Φρέσκο γάλα", "Γαλακτοκομικά", "Προιόντα γάλατος", 1.5, 10.0);

        System.out.println("Αναπαράσταση προϊόντος: " + product.toString());

        String expected = "Product{" +
                "title='Γάλα'" +
                ", description='Φρέσκο γάλα'" +
                ", category='Γαλακτοκομικά'" +
                ", subcategory='Προιόντα γάλατος'" +
                ", price=1.5" +
                ", quantity=10.0" +
                '}';

        assertEquals(expected, product.toString());
    }
}
