package api;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Η κλάση Admin είναι υπο κλάση της User και παρέχει λειτουργικότητες για τη διαχείριση προϊόντων
 * και των σχετικών λειτουργιών τους. Επιτρέπει την εισαγωγή, επεξεργασία, αναζήτηση και ανάλυση δεδομένων προϊόντων.
 */
public class Admin extends User {

    private final Map<String, List<Product>> productMap;

    /**
     * Κατασκευαστής της κλάσης Admin. Αρχικοποιεί τον Admin με τα καθορισμένα διαπιστευτήρια
     * και δημιουργεί έναν χάρτη για την ταξινόμηση προϊόντων ανά κατηγορία.
     *
     * @param username    το όνομα χρήστη του διαχειριστή
     * @param password    ο κωδικός πρόσβασης του διαχειριστή
     * @param role        ο ρόλος του χρήστη (διαχειριστής)
     * @param productMap  ο αρχικός κατάλογος προϊόντων ταξινομημένος ανά κατηγορία
     */
    public Admin(String username, String password, String role, Map<String, List<Product>> productMap) {
        super(username, password, role);
        this.productMap = productMap;
    }

    /**
     * Προσθέτει ένα νέο προϊόν στον κατάλογο. Εάν η κατηγορία δεν υπάρχει, δημιουργείται.
     *
     * @param newProduct το προϊόν που θα προστεθεί
     */
    public void EnterProduct(Product newProduct) {
        productMap.putIfAbsent(newProduct.getCategory(), new ArrayList<>());
        productMap.get(newProduct.getCategory()).add(newProduct);
        System.out.println("Το προϊόν " + newProduct.getTitle() + " προστέθηκε στην κατηγορία: " + newProduct.getCategory());
    }

    /**
     * Επεξεργάζεται ένα υπάρχον προϊόν στον κατάλογο με βάση την κατηγορία και τον τίτλο του προϊόντος.
     *
     * @param category       η κατηγορία του προϊόντος που θα επεξεργαστεί
     * @param productTitle   ο τίτλος του προϊόντος που θα επεξεργαστεί
     * @param editedProduct  τα ενημερωμένα στοιχεία του προϊόντος
     */
    public void EditProduct(String category, String productTitle, Product editedProduct) {
        List<Product> products = productMap.get(category);
        if (products != null) {
            for (int i = 0; i < products.size(); i++) {
                if (products.get(i).getTitle().equalsIgnoreCase(productTitle)) {
                    products.set(i, editedProduct);
                    System.out.println("Το προϊόν " + productTitle + " ενημερώθηκε επιτυχώς.");
                    return;
                }
            }
        }
        System.out.println("Το προϊόν " + productTitle + " δε βρέθηκε στην κατηγορία " + category);
    }

    /**
     * Αναζητεί προϊόντα με βάση τον τίτλο και/ή την κατηγορία.
     *
     * @param title    ο τίτλος του προϊόντος για αναζήτηση (προαιρετικό)
     * @param category η κατηγορία του προϊόντος για αναζήτηση (προαιρετικό)
     * @return μια λίστα προϊόντων που ταιριάζουν στα κριτήρια αναζήτησης
     */
    public List<Product> searchProducts(String title, String category) {
        List<Product> result = new ArrayList<>();

        // Αναζήτηση με τίτλο και κατηγορία
        if (title != null && !title.isEmpty() && category != null && !category.isEmpty()) {
            for (String cat : productMap.keySet()) {
                if (cat.equalsIgnoreCase(category)) {
                    for (Product product : productMap.get(cat)) {
                        if (product.getTitle().toLowerCase().contains(title.toLowerCase())) {
                            result.add(product);
                        }
                    }
                }
            }
        }
        // Αναζήτηση μόνο με τίτλο
        else if (title != null && !title.isEmpty()) {
            for (List<Product> products : productMap.values()) {
                for (Product product : products) {
                    if (product.getTitle().toLowerCase().contains(title.toLowerCase())) {
                        result.add(product);
                    }
                }
            }
        }
        // Αναζήτηση μόνο με κατηγορία
        else if (category != null && !category.isEmpty()) {
            for (String cat : productMap.keySet()) {
                if (cat.equalsIgnoreCase(category)) {
                    result.addAll(productMap.get(cat));
                }
            }
        }

        return result;
    }

    /**
     * Επιστρέφει προϊόντα που έχουν εξαντληθεί (ποσότητα μικρότερη ή ίση με 0).
     *
     * @return μια λίστα προϊόντων που έχουν εξαντληθεί
     */
    public List<Product> OutOfStockProducts() {
        List<Product> outOfStock = new ArrayList<>();

        // Διασχίζουμε όλες τις κατηγορίες και τα προϊόντα
        for (List<Product> products : productMap.values()) {
            for (Product product : products) {
                if (product.getQuantity() <= 0) {
                    outOfStock.add(product);
                }
            }
        }

        return outOfStock;
    }

    /**
     * Επιστρέφει τα πιο επιθυμητά προϊόντα με βάση τις παραγγελίες.
     *
     * @param orderHistories λίστα από καλάθια αγορών που περιλαμβάνουν ιστορικό παραγγελιών
     * @return ένας χάρτης που αντιστοιχεί προϊόντα με τη συνολική ποσότητα που παραγγέλθηκαν
     */
    public Map<Product, Integer> MostOrderedProducts(List<ShoppingCart> orderHistories) {
        Map<Product, Integer> productOrderCount = new HashMap<>();

        // Διασχίζουμε όλες τις παραγγελίες που δίνονται ως είσοδος
        for (ShoppingCart cart : orderHistories) {
            // Για κάθε προϊόν στο καλάθι
            for (Map.Entry<Product, Double> entry : cart.getCart().entrySet()) {
                Product product = entry.getKey();
                Double quantity = entry.getValue();
                // Προσθέτουμε την ποσότητα στον χάρτη
                productOrderCount.put(product, (int) (productOrderCount.getOrDefault(product, 0) + quantity));
            }
        }

        return productOrderCount;
    }
}