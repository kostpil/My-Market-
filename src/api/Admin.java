package api;//Κλάση διαχειριστή, υποκλάση του user

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Admin extends User {

    private Product product;
    private String username, password, role;
    private Map<String, List<Product>> productMap;


    public Admin(String username,String password,String role, Map<String, List<Product>> productMap) {
        super(username,password,role);
        this.productMap = productMap;
    }
    public void EnterProduct(){
        productMap.putIfAbsent(product.getCategory(), new ArrayList<>());
        productMap.get(product.getCategory()).add(product);
        System.out.println("Product " + product.getTitle() + " added successfully to category " + product.getCategory());
    }

    public void EditProduct(String category, String productTitle, Product editedProduct){
        List<Product> products = productMap.get(category);
        if (products != null) {
            for (int i = 0; i < products.size(); i++) {
                if (products.get(i).getTitle().equalsIgnoreCase(productTitle)) {
                    products.set(i, editedProduct);
                    System.out.println("Product " + productTitle + " updated successfully.");
                    return;
                }
            }
        }
        System.out.println("Product " + productTitle + " not found in category " + category);
    }

    public List<Product> searchProduct(String title) {
        List<Product> matchingProducts = new ArrayList<>();

        // Διασχίζουμε όλες τις κατηγορίες
        for (List<Product> products : productMap.values()) {
            // Ελέγχουμε κάθε προϊόν στην κατηγορία
            for (Product product : products) {
                if (product.getTitle().toLowerCase().contains(title.toLowerCase())) {
                    matchingProducts.add(product);
                }
            }
        }

        return matchingProducts;
    }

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
    public Map<Product, Integer> MostOrderedProducts(List<OrderHistory> orderHistories) {
        Map<Product, Integer> productOrderCount = new HashMap<>();

        // Διασχίζουμε όλες τις παραγγελίες
        for (OrderHistory orderHistory : orderHistories) {
            for (ShoppingCart cart : orderHistory.getOrders()) {
                for (Product product : cart.getCart().keySet()) {
                    // Αυξάνουμε τον αριθμό εμφανίσεων του προϊόντος
                    productOrderCount.put(product, productOrderCount.getOrDefault(product, 0) + 1);
                }
            }
        }

        return productOrderCount;
    }
}
