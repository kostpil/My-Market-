//ΚΛΑΣΗ ΓΙΑ ΝΑ ΞΕΧΩΡΙΖΟΝΤΑΙ Ο ADMIN ΑΠΟ ΤΟΝ CUSTOMER
package api;

import java.io.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;

public class UserDetermine {
    private static Map<String, User> users; // Χάρτης για αποθήκευση χρηστών
    private User loggedInUser;        // Ο χρήστης που είναι συνδεδεμένος
    private List<Product> products;   // Λίστα προϊόντων

    // Κατασκευαστής
    public UserDetermine() {
        users = new HashMap<>();  // Δημιουργία νέου HashMap
        loggedInUser = null;
        products = new ArrayList<>();  // Αρχικοποίηση της λίστας προϊόντων
        initializeUsers();
        loadProductsFromFile();

        // Αρχικοποίηση προεπιλεγμένων χρηστών
        try {
            this.products = ProductLoader.loadProducts("products.txt"); // Φόρτωση από το αρχείο
        } catch (Exception e) {
            System.out.println("Σφάλμα κατά τη φόρτωση προϊόντων: " + e.getMessage());
        }
    }
    private void loadProductsFromFile() {
        try {
            // Φορτώνουμε τα προϊόντα από το αρχείο
            this.products = ProductLoader.loadProducts("products.txt");  // Διασφαλίζουμε ότι τα προϊόντα φορτώνονται
        } catch (IOException e) {
            System.out.println("Σφάλμα κατά τη φόρτωση προϊόντων: " + e.getMessage());
        }
    }
    public void saveProductsToFile() {
        try {
            ProductLoader.saveProducts(products, "products.txt");  // Αποθήκευση προϊόντων στο αρχείο
        } catch (IOException e) {
            System.out.println("Σφάλμα κατά την αποθήκευση προϊόντων: " + e.getMessage());
        }
    }

    // Αρχικοποίηση προεπιλεγμένων Admins και Customers
    private void initializeUsers() {
        // Προσθήκη Admins
        users.put("admin1", new User("admin1", "password1", "Admin"));
        users.put("admin2", new User("admin2", "password2", "Admin"));

        // Προσθήκη Customers
        users.put("user1", new User("user1", "password1", "Customer"));
        users.put("user2", new User("user2", "password2", "Customer"));
    }

    // Μέθοδος Login
    public User login(String username, String password) {
        User user = users.get(username);
        if (user != null && user.validateCredentials(password)) {
            loggedInUser = user;
            System.out.println("Login successful for user: " + username);
            return loggedInUser;
        }
        System.out.println("Invalid username or password.");
        return null;
    }



    // Μέθοδος Logout
    public void logout() {
        if (loggedInUser != null) {
            System.out.println("User " + loggedInUser.getUserName() + " has been logged out.");
            loggedInUser = null;
        } else {
            System.out.println("No user is currently logged in.");
        }
    }
    public boolean registerUser(String username, String password, String role) {
        if (users.containsKey(username)) {
            System.out.println("Username already exists: " + username);
            return false; // Αποτυχημένη εγγραφή λόγω ύπαρξης του ονόματος
        }

        users.put(username, new User(username, password, role));
        System.out.println("Registration successful for user: " + username);
        return true;
    }

    public Map<String, User> getUsers() {
        return users;
    }
    // Μέθοδος Εγγραφής Πελάτη
    public boolean registerCustomer(String username, String password, String role) {
        if (users.containsKey(username)) {
            System.out.println("Username already exists: " + username);
            return false;
        }

        // Δημιουργία νέου χρήστη με τον ρόλο που έχει επιλέξει
        users.put(username, new User(username, password, role));
        System.out.println("Registration successful for user: " + username);
        return true;
    }

    public User getLoggedInUser() {
        return loggedInUser;
    }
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
    public String searchProducts(String title, String category, String subcategory) {
        List<Product> allProducts = getProducts();
        StringBuilder result = new StringBuilder();

        for (Product product : allProducts) {
            boolean matches = true;

            // Έλεγχος για τίτλο
            if (title != null && !title.isEmpty() && !product.getTitle().toLowerCase().contains(title.toLowerCase())) {
                matches = false;
            }

            // Έλεγχος για κατηγορία
            if (category != null && !category.isEmpty() && !product.getCategory().toLowerCase().equals(category.toLowerCase())) {
                matches = false;
            }

            // Έλεγχος για υποκατηγορία
            if (subcategory != null && !subcategory.isEmpty() && !product.getSubcategory().toLowerCase().equals(subcategory.toLowerCase())) {
                matches = false;
            }

            // Αν το προϊόν ταιριάζει με τα κριτήρια
            if (matches) {
                result.append("Τίτλος: ").append(product.getTitle()).append("\n")
                        .append("Κατηγορία: ").append(product.getCategory()).append("\n")
                        .append("Υποκατηγορία: ").append(product.getSubcategory()).append("\n")
                        .append("Τιμή: ").append(product.getPrice()).append("€\n\n");
            }
        }

        return result.toString();  // Επιστρέφει τα αποτελέσματα της αναζήτησης
    }
    // Μέθοδος για να επιστρέψει τη λίστα των προϊόντων

    public void editProduct(Product product, String title, String description, double price, double quantity) {
        product.setTitle(title);
        product.setDescription(description);
        product.setPrice(price);
        product.setQuantity(quantity);
        saveProductsToFile();   // Αποθήκευση των προϊόντων στο αρχείο
    }

    // Μέθοδος για την προσθήκη προϊόντος
    public void addProduct(Product product) {
        products.add(product);  // Προσθήκη του νέου προϊόντος στη λίστα
        saveProductsToFile();   // Αποθήκευση των προϊόντων στο αρχείο
    }

    // Μέθοδος για την επιστροφή της λίστας των προϊόντων
    public List<Product> getProducts() {
        return products; // Επιστρέφει τη λίστα προϊόντων, δεν είναι πια null
    }
    public void loadUsersFromFile(String filePath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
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

}