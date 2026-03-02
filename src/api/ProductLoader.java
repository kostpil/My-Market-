package api;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Η κλάση ProductLoader είναι υπεύθυνη για τη φόρτωση των προϊόντων από ένα αρχείο.
 */
public class ProductLoader {

    /**
     * Φορτώνει τα προϊόντα από το αρχείο που καθορίζεται από τη διαδρομή.
     *
     * @param filePath η διαδρομή του αρχείου που περιέχει τα δεδομένα των προϊόντων
     * @return μια λίστα με τα προϊόντα που φορτώθηκαν
     * @throws IOException αν το αρχείο δε βρεθεί ή προκύψει σφάλμα κατά την ανάγνωση
     */
    public static List<Product> loadProducts(String filePath) throws IOException {
        System.out.println("Products loaded successfully from products.txt"); // Ενημερωτικό μήνυμα για επιτυχή φόρτωση
        List<Product> products = new ArrayList<>();

        // Χρήση ClassLoader για την εύρεση του αρχείου
        InputStream inputStream = ProductLoader.class.getClassLoader().getResourceAsStream(filePath);
        if (inputStream == null) {
            throw new FileNotFoundException("File not found: " + filePath);
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Αν η γραμμή ξεκινάει με "Τίτλος:", ξεκινάει η ανάγνωση προϊόντος
                if (line.startsWith("Τίτλος:")) {
                    String title = line.replace("Τίτλος:", "").trim();
                    String description = reader.readLine().replace("Περιγραφή:", "").trim();
                    String category = reader.readLine().replace("Κατηγορία:", "").trim();
                    String subcategory = reader.readLine().replace("Υποκατηγορία:", "").trim();
                    double price = Double.parseDouble(reader.readLine().replace("Τιμή:", "").replace("€", "").trim().replace(",", "."));
                    String quantityLine = reader.readLine().replace("Ποσότητα:", "").trim();

                    // Επεξεργασία ποσότητας (κιλά ή τεμάχια)
                    double quantity;
                    if (quantityLine.contains("kg")) {
                        quantity = Double.parseDouble(quantityLine.replace("kg", "").trim().replace(",", "."));
                    } else {
                        quantity = Double.parseDouble(quantityLine.replace("τεμάχια", "").trim().replace(",", "."));
                    }

                    // Δημιουργία και προσθήκη του προϊόντος στη λίστα
                    Product product = new Product(title, description, category, subcategory, price, quantity);
                    products.add(product);
                }
            }
        }

        return products;
    }
}