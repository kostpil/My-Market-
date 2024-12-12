package gui;

import api.UserDetermine;
import gui.AdminGUI;
import gui.CustomerGUI;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginForm extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;

    public LoginForm() {
        // Ρύθμιση παραθύρου
        setTitle("Login");
        setSize(300, 200);
        setLocationRelativeTo(null);  // Κεντραρισμένο στην οθόνη

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  // Αυτό θα τερματίσει την εφαρμογή όταν πατηθεί το κουμπί X

        JPanel panel = new JPanel();
        add(panel);
        panel.setLayout(null);

        // Δημιουργία και προσθήκη στοιχείων UI
        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(10, 20, 80, 25);
        panel.add(userLabel);

        usernameField = new JTextField(20);
        usernameField.setBounds(100, 20, 165, 25);
        panel.add(usernameField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(10, 50, 80, 25);
        panel.add(passwordLabel);

        passwordField = new JPasswordField(20);
        passwordField.setBounds(100, 50, 165, 25);
        panel.add(passwordField);

        loginButton = new JButton("Login");
        loginButton.setBounds(10, 80, 255, 25);
        panel.add(loginButton);

        // Ενέργεια όταν ο χρήστης πατάει το κουμπί Login
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());

                // Έλεγχος για σύνδεση
                if (validateLogin(username, password)) {
                    // Αν είναι Admin ή Customer, ανοίγει το κατάλληλο GUI
                    UserDetermine userDetermine = null;
                    if (username.startsWith("admin")) {
                        // Δημιουργεί το παράθυρο Admin
                        new AdminGUI(userDetermine); // Άνοιγμα AdminGUI
                    } else {
                        // Δημιουργεί το παράθυρο Customer
                        new CustomerGUI(userDetermine); // Άνοιγμα CustomerGUI
                    }
                    setVisible(false);  // Κλείνει το login παράθυρο
                } else {
                    // Αν δεν είναι σωστά τα στοιχεία
                    JOptionPane.showMessageDialog(null, "Invalid username or password");
                }
            }
        });
    }

    // Μέθοδος για έλεγχο του login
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
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new LoginForm().setVisible(true);  // Εμφάνιση του login παράθυρου
            }
        });
    }
}