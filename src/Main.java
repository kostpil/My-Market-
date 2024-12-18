import api.Product;
import api.ProductLoader;
import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String filePath = "products.txt"; // File path
        List<Product> products;

        try {
            // Load products
            products = ProductLoader.loadProducts(filePath);
            System.out.println("Products loaded successfully.");
        } catch (IOException e) {
            System.err.println("Error loading products: " + e.getMessage());
            return; // Exit the program if loading fails
        }

        // Simulate successful user loading (example)
        System.out.println("Users loaded successfully.");

        // Launch GUI
        System.out.println("Launching GUI...");
        launchGUI(products);
    }

    private static void launchGUI(List<Product> products) {
        // Placeholder for GUI logic
        System.out.println("GUI launched! (replace this with actual GUI code)");
    }
}
