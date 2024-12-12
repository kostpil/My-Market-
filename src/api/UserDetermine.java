package api;

import java.util.HashMap;
import java.util.Map;

public class UserDetermine {
    private Map<String, User> users; // Χάρτης για αποθήκευση χρηστών
    private User loggedInUser;      // Ο χρήστης που είναι συνδεδεμένος

    // Κατασκευαστής
    public UserDetermine() {
        users = new HashMap<>();  // Δημιουργία νέου HashMap
        loggedInUser = null;
        initializeUsers();        // Αρχικοποίηση προεπιλεγμένων χρηστών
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

    // Μέθοδος Εγγραφής Πελάτη
    public boolean registerCustomer(String username, String password) {
        if (users.containsKey(username)) {
            System.out.println("Username already exists: " + username);
            return false;
        }

        users.put(username, new User(username, password, "Customer"));
        System.out.println("Registration successful for customer: " + username);
        return true;
    }

    public User getLoggedInUser() {
        return loggedInUser;
    }

    public String searchProducts(String trim) {
        return trim;
    }
}