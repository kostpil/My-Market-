package api;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Η κλάση UserDetermine διαχειρίζεται χρήστες και προϊόντα.
 * Παρέχει μεθόδους για εγγραφή, σύνδεση, αποσύνδεση, και αναζήτηση προϊόντων,
 * καθώς και φόρτωση και αποθήκευση χρηστών και προϊόντων σε αρχεία.
 */
public class UserDetermine {
    private static Map<String, User> users; // Χάρτης για αποθήκευση χρηστών
    private User loggedInUser;        // Ο χρήστης που είναι συνδεδεμένος
    private List<Product> products;   // Λίστα προϊόντων

    /**
     * Κατασκευαστής που αρχικοποιεί την κλάση και φορτώνει χρήστες και προϊόντα από τα αρχεία.
     */
    public UserDetermine() {
        users = new HashMap<>();  // Δημιουργία νέου HashMap για τους χρήστες
        loggedInUser = null;
        products = new ArrayList<>();  // Αρχικοποίηση της λίστας προϊόντων

        // Φόρτωση χρηστών και προϊόντων
        loadUsersFromFile("users.txt");
        loadProductsFromFile();
    }

    /**
     * Αναζητά προϊόντα που ταιριάζουν με τα δεδομένα κριτήρια (τίτλος, κατηγορία, υποκατηγορία).
     *
     * @param searchType Ο τύπος αναζήτησης (π.χ. "title", "category", "subcategory").
     * @param query      Το κείμενο αναζήτησης.
     * @return Λίστα προϊόντων που πληρούν τα κριτήρια.
     */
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

    /**
     * Αποθηκεύει τους χρήστες σε αρχείο.
     *
     * @param filePath Η διαδρομή του αρχείου στο οποίο θα αποθηκευτούν οι χρήστες.
     */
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

    /**
     * Φορτώνει τους χρήστες από αρχείο.
     *
     * @param filePath Η διαδρομή του αρχείου από το οποίο θα φορτωθούν οι χρήστες.
     */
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

    /**
     * Συνδέει έναν χρήστη με βάση το username και τον κωδικό πρόσβασης.
     *
     * @param username Το όνομα χρήστη.
     * @param password Ο κωδικός πρόσβασης.
     * @return Ο χρήστης αν τα στοιχεία είναι σωστά, αλλιώς επιστρέφει null.
     */
    public User login(String username, String password) {
        User user = users.get(username);
        if (user != null && user.validateCredentials(password)) {
            loggedInUser = user;
            return loggedInUser;
        }
        return null;  // Επιστρέφει null αν ο χρήστης ή ο κωδικός είναι λάθος
    }

    /**
     * Αποσυνδέει τον χρήστη που είναι συνδεδεμένος.
     */
    public void logout() {
        if (loggedInUser != null) {
            loggedInUser = null;
            System.out.println("User logged out.");
        }
    }

    /**
     * Εγγράφει έναν νέο πελάτη στο σύστημα.
     *
     * @param firstName Το πρώτο όνομα του πελάτη.
     * @param lastName  Το επώνυμο του πελάτη.
     * @param username  Το όνομα χρήστη του πελάτη.
     * @param password  Ο κωδικός πρόσβασης του πελάτη.
     * @return true αν η εγγραφή ήταν επιτυχής, αλλιώς false.
     */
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

    /**
     * Φορτώνει τα προϊόντα από το αρχείο.
     */
    private void loadProductsFromFile() {
        try {
            this.products = ProductLoader.loadProducts("products.txt");
        } catch (IOException e) {
            System.out.println("Σφάλμα κατά τη φόρτωση προϊόντων: " + e.getMessage());
        }
    }

    /**
     * Αποθηκεύει τα προϊόντα σε αρχείο.
     */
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

    /**
     * Αναζητά προϊόντα με τίτλο, κατηγορία ή υποκατηγορία.
     *
     * @param title       Ο τίτλος του προϊόντος.
     * @param category    Η κατηγορία του προϊόντος.
     * @param subcategory Η υποκατηγορία του προϊόντος.
     * @return Μια συμβολοσειρά με τα προϊόντα που ταιριάζουν με τα κριτήρια.
     */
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
                boolean matches = title == null || title.isEmpty() || product.getTitle().toLowerCase().contains(title.toLowerCase());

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

        // Αν δε βρέθηκαν προϊόντα, επιστρέφουμε το κατάλληλο μήνυμα
        if (result.length() == 0) {
            result.append("Δεν βρέθηκαν προϊόντα με τα δοσμένα κριτήρια.");
        }

        return result.toString();
    }

    /**
     * Προσθέτει ένα νέο προϊόν στη λίστα προϊόντων και το αποθηκεύει.
     *
     * @param product Το προϊόν προς προσθήκη.
     */
    public void addProduct(Product product) {
        products.add(product);
        saveProductsToFile();
    }

    /**
     * Επιστρέφει τη λίστα με τα προϊόντα.
     *
     * @return Η λίστα προϊόντων.
     */
    public List<Product> getProducts() {
        return products;
    }

    /**
     * Επιστρέφει τον χρήστη που είναι αυτή τη στιγμή συνδεδεμένος.
     *
     * @return Ο χρήστης που είναι συνδεδεμένος.
     */
    public User getCurrentUser() {
        return loggedInUser;
    }
}