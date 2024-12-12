
import api.Product;
import api.ProductLoader;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        System.out.println("Searching for file at: " + new File("products.txt").getAbsolutePath());

        String filePath = "products.txt"; // Διαδρομή αρχείου
        List<Product> products = ProductLoader.loadProducts("C:/path/to/your/project/src/products.txt");
        try {
            products = ProductLoader.loadProducts("products.txt");
            System.out.println("Products loaded successfully.");
        } catch (IOException e) {
            System.out.println("Σφάλμα κατά τη φόρτωση των προϊόντων: " + e.getMessage());
        }

        // Εμφάνιση προϊόντων
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n--- Διαχείριση Προϊόντων ---");
            System.out.println("1. Εμφάνιση όλων των προϊόντων");
            System.out.println("2. Ενημέρωση ποσότητας προϊόντος");
            System.out.println("3. Έξοδος και αποθήκευση αλλαγών");
            System.out.print("Επιλογή: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Καθαρισμός scanner

            switch (choice) {
                case 1:
                    // Εμφάνιση προϊόντων
                    System.out.println("\nΠροϊόντα:");
                    for (Product product : products) {
                        System.out.println(product);
                    }
                    break;

                case 2:
                    // Ενημέρωση ποσότητας
                    System.out.print("Εισάγετε το όνομα του προϊόντος: ");
                    String productName = scanner.nextLine();

                    Product foundProduct = null;
                    for (Product product : products) {
                        if (product.getTitle().equalsIgnoreCase(productName)) {
                            foundProduct = product;
                            break;
                        }
                    }

                    if (foundProduct != null) {
                        System.out.print("Εισάγετε νέα ποσότητα: ");
                        double newQuantity = scanner.nextDouble();
                        foundProduct.setQuantity(newQuantity);
                        System.out.println("Η ποσότητα ενημερώθηκε!");
                    } else {
                        System.out.println("Το προϊόν δεν βρέθηκε.");
                    }
                    break;

                case 3:
                    // Αποθήκευση και έξοδος
                    try {
                        ProductLoader.saveProducts(products, filePath);
                        System.out.println("Οι αλλαγές αποθηκεύτηκαν!");
                    } catch (Exception e) {
                        System.err.println("Σφάλμα κατά την αποθήκευση: " + e.getMessage());
                    }
                    running = false;
                    break;

                default:
                    System.out.println("Μη έγκυρη επιλογή.");
            }
        }

        System.out.println("Το πρόγραμμα τερματίστηκε.");
    }


}