//ΕΤΟΙΜΟ ΑΠΟ ΣΧΟΛΙΑ
package api;//Κλάση διαχειριστή, υποκλάση του user

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Admin extends User {

    private Product product;
    private String username, password, role;
    private Map<String, List<Product>> productMap;

    //κατασκευαστής διαχειριστή που καλεί την υπερκλάση του και δημιουργεί ενα map-κατάλογο για προιόντα
    public Admin(String username,String password,String role, Map<String, List<Product>> productMap) {
        super(username,password,role);
        this.productMap = productMap;
    }

    //μέθοδος που εισάγει προιόν
    public void EnterProduct(Product newProduct){
        productMap.putIfAbsent(newProduct.getCategory(), new ArrayList<>());
        productMap.get(newProduct.getCategory()).add(newProduct);
        System.out.println("Product " + newProduct.getTitle() + " added successfully to category " + newProduct.getCategory());
    }

    //επεξεργάζεται προιόν
    public void EditProduct(String category, String productTitle, Product editedProduct){
        List<Product> products = productMap.get(category);
        if (products != null) {
            for (int i = 0; i < products.size(); i++) {
                if (products.get(i).getTitle().equalsIgnoreCase(productTitle)) {
                    products.set(i, editedProduct);
                    System.out.println("Το ποροϊόν " + productTitle + " ενημερώθηκε επιτυχώς.");
                    return;
                }
            }
        }
        System.out.println("Το ποροϊόν " + productTitle + " δε βρέθηκε στην κατηγορία " + category);
    }

    //αναζητεί προιόν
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

    public Map<String, List<Product>> getProductCatalog() {
        return productMap;
    }


    //επιστρέφει προιόντα που έχουν τελειώσει
    public List<Product> OutOfStockProducts() {
        List<Product> outOfStock = new ArrayList<>();

        // Διασχίζουμε όλες τις κατηγορίες και τα προϊόντα
        HashMap<Object, Object> productCatalog;
        for (List<Product> products : productMap.values()) {
            for (Product product : products) {
                if (product.getQuantity() <= 0) {
                    outOfStock.add(product);
                }
            }
        }

        return outOfStock;
    }

    //επιστρέφει τα πιο επιθημητά προιόντα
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
