package api;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserDetermine {
    private static Map<String, User> users; // Χάρτης για αποθήκευση χρηστών
    private User loggedInUser;        // Ο χρήστης που είναι συνδεδεμένος
    private List<Product> products;   // Λίστα προϊόντων
    private final List<String> reservedUsernames = List.of("admin1", "admin2", "user1", "user2"); // Προκαθορισμένα usernames

    // Κατασκευαστής
    public UserDetermine() {
        users = new HashMap<>();  // Δημιουργία νέου HashMap
        loggedInUser = null;
        products = new ArrayList<>();  // Αρχικοποίηση της λίστας προϊόντων

        // Φόρτωση χρηστών και προϊόντων
        loadUsersFromFile("users.txt");
        loadProductsFromFile();
    }

    // Μέθοδος για την αποθήκευση χρηστών στο αρχείο
    public void saveUsersToFile(String filePath) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (User user : users.values()) {
                writer.write(user.getUserName() + "," + user.getPassword() + "," + user.getRole() + "\n");
            }
            System.out.println("Users saved successfully to " + filePath);
        } catch (IOException e) {
            System.out.println("Error saving users: " + e.getMessage());
        }
    }

    // Μέθοδος για τη φόρτωση χρηστών από το αρχείο
    public void loadUsersFromFile(String filePath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue; // Παράβλεψη κενών γραμμών

                String[] parts = line.split(",");
                if (parts.length != 3) {
                    System.out.println("Invalid user entry: " + line);
                    continue;
                }

                String username = parts[0];
                String password = parts[1];
                String role = parts[2];
                users.put(username, new User(username, password, role));
            }
            System.out.println("Users loaded successfully from " + filePath);
        } catch (IOException e) {
            System.out.println("Error loading users: " + e.getMessage());
        }
    }

    // Μέθοδος Login
    public User login(String username, String password) {
        User user = users.get(username);
        if (user != null && user.validateCredentials(password)) {
            loggedInUser = user;
            return loggedInUser;
        }
        return null;  // Επιστρέφει null αν ο χρήστης ή ο κωδικός είναι λάθος
    }

    // Μέθοδος Logout
    public void logout() {
        if (loggedInUser != null) {
            loggedInUser = null;
            System.out.println("User logged out.");
        }
    }

    // Μέθοδος Εγγραφής Πελάτη
    public boolean registerCustomer(String firstName, String lastName, String username, String password) {
        if (users.containsKey(username)) {
            return false;  // Αν το username υπάρχει ήδη, επιστρέφει false
        }

        // Δημιουργία νέου χρήστη
        User newUser = new User(username, password, "Customer");
        newUser.setFirstName(firstName);  // Χρήση της μεθόδου setFirstName
        newUser.setLastName(lastName);    // Χρήση της μεθόδου setLastName

        users.put(username, newUser);
        saveUsersToFile("users.txt");  // Αποθήκευση των χρηστών στο αρχείο

        return true;  // Επιστρέφει true αν η εγγραφή ήταν επιτυχής
    }

    // Επιστρέφει τον συνδεδεμένο χρήστη
    public User getLoggedInUser() {
        return loggedInUser;
    }

    // Φόρτωση προϊόντων
    private void loadProductsFromFile() {
        try {
            this.products = ProductLoader.loadProducts("products.txt");
        } catch (IOException e) {
            System.out.println("Σφάλμα κατά τη φόρτωση προϊόντων: " + e.getMessage());
        }
    }

    // Αποθήκευση προϊόντων
    public void saveProductsToFile() {
        try {
            ProductLoader.saveProducts(products, "products.txt");
        } catch (IOException e) {
            System.out.println("Σφάλμα κατά την αποθήκευση προϊόντων: " + e.getMessage());
        }
    }

    // Αναζήτηση προϊόντων με τίτλο, κατηγορία, υποκατηγορία
    public String searchProducts(String title, String category, String subcategory) {
        StringBuilder result = new StringBuilder();

        for (Product product : products) {
            boolean matches = true;

            if (title != null && !title.isEmpty() && !product.getTitle().toLowerCase().contains(title.toLowerCase())) {
                matches = false;
            }

            if (category != null && !category.isEmpty() && !product.getCategory().equalsIgnoreCase(category)) {
                matches = false;
            }

            if (subcategory != null && !subcategory.isEmpty() && !product.getSubcategory().equalsIgnoreCase(subcategory)) {
                matches = false;
            }

            if (matches) {
                result.append("Title: ").append(product.getTitle())
                        .append("\nCategory: ").append(product.getCategory())
                        .append("\nSubcategory: ").append(product.getSubcategory())
                        .append("\nPrice: ").append(product.getPrice())
                        .append("€\nQuantity: ").append((int) product.getQuantity()) // Εμφάνιση ποσότητας ως int
                        .append("\n\n");
            }
        }

        if (result.length() == 0) {
            result.append("Δεν βρέθηκαν προϊόντα με τα δοσμένα κριτήρια.");
        }

        return result.toString();
    }

    // Μέθοδος για την επιστροφή όλων των προϊόντων που περιλαμβάνουν το μέρος του τίτλου
    public List<Product> getProductsByTitlePart(String titlePart) {
        List<Product> matchingProducts = new ArrayList<>();
        for (Product product : products) {
            if (product.getTitle().toLowerCase().contains(titlePart.toLowerCase())) {
                matchingProducts.add(product);
            }
        }
        return matchingProducts;
    }

    // Προσθήκη προϊόντος
    public void addProduct(Product product) {
        products.add(product);
        saveProductsToFile();
    }

    // Ενημέρωση προϊόντος
    public void editProduct(Product product, String title, String description, double price, double quantity) {
        product.setTitle(title);
        product.setDescription(description);
        product.setPrice(price);
        product.setQuantity(quantity);
        saveProductsToFile();
    }

    // Επιστροφή λίστας προϊόντων
    public List<Product> getProducts() {
        return products;
    }
}