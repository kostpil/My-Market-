//ΦΟΡΤΩΝΕΙ ΤΑ ΠΡΟΙΟΝΤΑ ΑΠΟ ΤΟ ΑΡΧΕΙΟ
package api;

import api.Product;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ProductLoader {

    // Φορτώνει τα προϊόντα από το αρχείο
    public static List<Product> loadProducts(String filePath) throws IOException {
        System.out.println("Products loaded successfully from users.txt");  // Εκτυπώνει κάθε γραμμή
        List<Product> products = new ArrayList<>();

        // Χρήση ClassLoader για εύρεση του αρχείου
        InputStream inputStream = ProductLoader.class.getClassLoader().getResourceAsStream(filePath);
        if (inputStream == null) {
            throw new FileNotFoundException("File not found: " + filePath);
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("Τίτλος:")) {
                    String title = line.replace("Τίτλος:", "").trim();
                    String description = reader.readLine().replace("Περιγραφή:", "").trim();
                    String category = reader.readLine().replace("Κατηγορία:", "").trim();
                    String subcategory = reader.readLine().replace("Υποκατηγορία:", "").trim();
                    double price = Double.parseDouble(reader.readLine().replace("Τιμή:", "").replace("€", "").trim().replace(",", "."));
                    String quantityLine = reader.readLine().replace("Ποσότητα:", "").trim();

                    double quantity;
                    if (quantityLine.contains("kg")) {
                        quantity = Double.parseDouble(quantityLine.replace("kg", "").trim().replace(",", "."));
                    } else {
                        quantity = Double.parseDouble(quantityLine.replace("τεμάχια", "").trim().replace(",", "."));
                    }

                    Product product = new Product(title, description, category, subcategory, price, quantity);
                    products.add(product);
                }
            }
        }
        return products;
    }
    // Αποθηκεύει τα προϊόντα στο αρχείο
    public static void saveProducts(List<Product> products, String filePath) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (Product product : products) {
                writer.write("Τίτλος: " + product.getTitle() + "\n");
                writer.write("Περιγραφή: " + product.getDescription() + "\n");
                writer.write("Κατηγορία: " + product.getCategory() + "\n");
                writer.write("Υποκατηγορία: " + product.getSubcategory() + "\n");
                writer.write("Τιμή: " + String.format("%.2f€", product.getPrice()) + "\n");

                if (product.getCategory().equalsIgnoreCase("Φρέσκα τρόφιμα")) {
                    writer.write("Ποσότητα: " + String.format("%.2fkg", product.getQuantity()) + "\n");
                } else {
                    writer.write("Ποσότητα: " + String.format("%.0f τεμάχια", product.getQuantity()) + "\n");
                }

                writer.write("\n");
            }
        }
    }
}
