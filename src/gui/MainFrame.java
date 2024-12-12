package gui;

import api.UserDetermine;

import javax.swing.*;
import java.awt.*;

/**
 * MainFrame: Η κύρια φόρμα σύνδεσης.
 */
public class MainFrame extends JFrame {
    private UserDetermine userDetermine;

    public MainFrame(UserDetermine userDetermine) {
        this.userDetermine = userDetermine;

        // Ρύθμιση παραθύρου
        setTitle("Login");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Τερματισμός όταν πατηθεί το X
        setLocationRelativeTo(null); // Τοποθέτηση στο κέντρο της οθόνης

        // Δημιουργία πάνελ
        JPanel panel = new JPanel();
        panel.setLayout(null);
        add(panel);

        // Ετικέτα για το username
        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(10, 20, 80, 25);
        panel.add(userLabel);

        // Πεδίο για το username
        JTextField usernameField = new JTextField(20);
        usernameField.setBounds(100, 20, 165, 25);
        panel.add(usernameField);

        // Ετικέτα για το password
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(10, 50, 80, 25);
        panel.add(passwordLabel);

        // Πεδίο για το password
        JPasswordField passwordField = new JPasswordField(20);
        passwordField.setBounds(100, 50, 165, 25);
        panel.add(passwordField);

        // Κουμπί login
        JButton loginButton = new JButton("Login");
        loginButton.setBounds(10, 80, 255, 25);
        panel.add(loginButton);

        // Ενέργεια για το login
        loginButton.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            // Έλεγχος credentials
            if (validateLogin(username, password)) {
                if (username.startsWith("admin")) {
                    // Άνοιγμα Admin GUI
                    new AdminGUI(userDetermine);
                } else {
                    // Άνοιγμα Customer GUI
                    new CustomerGUI(userDetermine);
                }
                dispose(); // Κλείσιμο του παραθύρου σύνδεσης
            } else {
                JOptionPane.showMessageDialog(this, "Invalid username or password.");
            }
        });

        setVisible(true);
    }

    // Μέθοδος για έλεγχο login
    private boolean validateLogin(String username, String password) {
        // Μπορείς να επεκτείνεις αυτή τη μέθοδο για να ελέγξεις τα credentials από μια βάση δεδομένων ή ένα αρχείο
        if (username.equals("admin1") && password.equals("password1")) {
            return true;  // Admin login
        } if (username.equals("user1") && password.equals("password1")) {
            return true;  // Customer login
        }
        if (username.equals("admin2") && password.equals("password2")) {
            return true;  // Admin login
        } if (username.equals("user2") && password.equals("password2")) {
            return true;  // Customer login
        }
        return false;  // Αν τα στοιχεία δεν είναι σωστά
    }


    public static void main(String[] args) {
        // Αρχικοποίηση UserDetermine
        UserDetermine userDetermine = new UserDetermine();
        SwingUtilities.invokeLater(() -> new MainFrame(userDetermine));
    }
}