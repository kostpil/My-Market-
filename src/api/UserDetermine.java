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
    private Customer customer;  // Αναφορά στον πελάτη
    private final OrderHistory orderHistory;

    // Κατασκευαστής
    public UserDetermine() {
        users = new HashMap<>();  // Δημιουργία νέου HashMap
        loggedInUser = null;
        products = new ArrayList<>();  // Αρχικοποίηση της λίστας προϊόντων

        // Φόρτωση χρηστών και προϊόντων
        loadUsersFromFile("users.txt");
        loadProductsFromFile();
        this.orderHistory = new OrderHistory();

    }
    public List<Product> searchMatchingProducts(String searchType, String query) {
        List<Product> result = new ArrayList<>();

        // Αναζήτηση με τίτλο, κατηγορία ή υποκατηγορία
        if ("title".equalsIgnoreCase(searchType)) {
            for (Product product : getProducts()) {
                if (product.getTitle().toLowerCase().contains(query.toLowerCase())) {
                    result.add(product);
                }
            }
        } else if ("category".equalsIgnoreCase(searchType)) {
            for (Product product : getProducts()) {
                if (product.getCategory().toLowerCase().contains(query.toLowerCase())) {
                    result.add(product);
                }
            }
        } else if ("subcategory".equalsIgnoreCase(searchType)) {
            for (Product product : getProducts()) {
                if (product.getSubcategory().toLowerCase().contains(query.toLowerCase())) {
                    result.add(product);
                }
            }
        }

        return result;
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
        newUser.setFirstName(firstName);
        newUser.setLastName(lastName);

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
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("src/products.txt"))) {  // Ανοίγουμε το αρχείο για εγγραφή
            for (Product product : products) {
                writer.write("Τίτλος: " + product.getTitle() + "\n");
                writer.write("Περιγραφή: " + product.getDescription() + "\n");
                writer.write("Κατηγορία: " + product.getCategory() + "\n");
                writer.write("Υποκατηγορία: " + product.getSubcategory() + "\n");
                writer.write("Τιμή: " + String.format("%.2f€", product.getPrice()) + "\n");

                // Ελέγχουμε αν είναι σε κιλά ή τεμάχια
                if (product.isMeasuredInKg()) {
                    writer.write("Ποσότητα: " + String.format("%.2fkg", product.getQuantity()) + "\n");
                } else {
                    writer.write("Ποσότητα: " + String.format("%.0f τεμάχια", product.getQuantity()) + "\n");
                }

                writer.write("\n");
            }
            System.out.println("Products saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving products: " + e.getMessage());
        }
    }

    // Αναζήτηση προϊόντων με τίτλο, κατηγορία, υποκατηγορία
    // Αναζήτηση προϊόντων με τίτλο, κατηγορία, υποκατηγορία
    public String searchProducts(String title, String category, String subcategory) {
        StringBuilder result = new StringBuilder();

        // Αν δεν έχει οριστεί τίτλος ή κατηγορία, επιστρέφουμε όλα τα προϊόντα
        if ((title == null || title.isEmpty()) && (category == null || category.isEmpty()) && (subcategory == null || subcategory.isEmpty())) {
            for (Product product : products) {
                result.append("Title: ").append(product.getTitle())
                        .append("\nCategory: ").append(product.getCategory())
                        .append("\nSubcategory: ").append(product.getSubcategory())
                        .append("\nPrice: ").append(product.getPrice())
                        .append("€\nQuantity: ").append((int) product.getQuantity()) // Εμφάνιση ποσότητας ως int
                        .append("\n\n");
            }
        } else {
            // Αν υπάρχει τίτλος ή κατηγορία ή υποκατηγορία, κάνουμε την αναζήτηση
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
        }

        // Αν δεν βρέθηκαν προϊόντα, επιστρέφουμε το κατάλληλο μήνυμα
        if (result.length() == 0) {
            result.append("Δεν βρέθηκαν προϊόντα με τα δοσμένα κριτήρια.");
        }

        return result.toString();
    }
    // Επιστροφή λίστας προϊόντων με βάση μερικό τίτλο
    public List<Product> findProductsByPartialTitle(String partialTitle) {
        List<Product> matchingProducts = new ArrayList<>();
        for (Product product : products) {
            if (product.getTitle().toLowerCase().contains(partialTitle.toLowerCase())) {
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
    public OrderHistory getOrderHistory() {
        return orderHistory; // Επιστρέφει το αντικείμενο OrderHistory
    }
    // Ενημέρωση προϊόντος
    public void editProduct(Product product, String title, String description, double price, double quantity) {
        // Ανανεώνουμε τα πεδία του προϊόντος
        product.setTitle(title);
        product.setDescription(description);
        product.setPrice(price);
        product.setQuantity(quantity);

        // Επανεγγραφή των προϊόντων στο αρχείο μετά την επεξεργασία
        saveProductsToFile();
    }

    public String readOrderHistory(String username) {
        String fileName = "order_history_" + username + ".txt"; // Διαδρομή του αρχείου ιστορικού
        StringBuilder history = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                history.append(line).append("\n");
            }
        } catch (IOException e) {
            history.append("Δεν υπάρχουν παραγγελίες στο ιστορικό.");
        }
        return history.toString();
    }
    // Επιστροφή λίστας προϊόντων
    public List<Product> getProducts() {
        return products;
    }
    public String getAllProducts() {
        StringBuilder sb = new StringBuilder();
        try {
            // Άνοιγμα του αρχείου Products.txt
            BufferedReader reader = new BufferedReader(new FileReader("Products.txt"));
            String line;

            // Ανάγνωση του αρχείου γραμμή-γραμμή
            while ((line = reader.readLine()) != null) {
                sb.append(line).append("\n");  // Προσθήκη κάθε γραμμής στον StringBuilder με νέο χαρακτήρα γραμμής
            }

            reader.close();  // Κλείσιμο του BufferedReader
        } catch (IOException e) {
            e.printStackTrace();  // Εμφάνιση του σφάλματος σε περίπτωση που υπάρχει πρόβλημα με το αρχείο
        }

        return sb.toString();  // Επιστροφή του περιεχομένου του αρχείου ως String
    }
    public void addOrder(ShoppingCart cart) {
        orderHistory.addOrder(cart); // Προσθήκη της παραγγελίας στο ιστορικό
    }
    // Βοηθητική μέθοδος για τη μορφοποίηση ενός προϊόντος σε String
    private String toString (Product product) {
        return "Title: " + product.getTitle() +
                "\nCategory: " + product.getCategory() +
                "\nSubcategory: " + product.getSubcategory() +
                "\nPrice: " + product.getPrice() +
                "€\nQuantity: " + (int) product.getQuantity() +
                "\n\n";
    }
    public User getCurrentUser() {
        return loggedInUser;
    }
}