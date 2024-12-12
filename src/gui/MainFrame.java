package gui;

import api.UserDetermine;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class MainFrame extends JFrame {
    private UserDetermine userDetermine;

    public MainFrame(UserDetermine userDetermine) {
        this.userDetermine = userDetermine;
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                userDetermine.saveUsersToFile("users.txt"); // Αποθήκευση χρηστών
                System.out.println("Application is closing. Users saved.");
                System.exit(0);
            }
        });
        // Ρύθμιση παραθύρου
        setTitle("Login / Register");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Τερματισμός όταν πατηθεί το X
        setLocationRelativeTo(null); // Τοποθέτηση στο κέντρο της οθόνης

        // Δημιουργία πάνελ
        JPanel panel = new JPanel();
        panel.setLayout(null);
        add(panel);

        // Ετικέτα καλωσορίσματος
        JLabel welcomeLabel = new JLabel("Καλώς ήρθατε!", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        welcomeLabel.setBounds(50, 10, 200, 25);
        panel.add(welcomeLabel);

        // Κουμπιά για Login και Register
        JButton loginButton = new JButton("Σύνδεση");
        JButton registerButton = new JButton("Εγγραφή");

        loginButton.setBounds(50, 50, 200, 30);
        registerButton.setBounds(50, 100, 200, 30);

        panel.add(loginButton);
        panel.add(registerButton);

        // Ενεργοποίηση κουμπιών
        loginButton.addActionListener(e -> {
            // Άνοιγμα της φόρμας σύνδεσης
            new LoginFrame(userDetermine);
            dispose();  // Κλείσιμο του παραθύρου Main
        });

        registerButton.addActionListener(e -> {
            // Άνοιγμα φόρμας εγγραφής
            String[] options = {"User", "Admin"};
            int choice = JOptionPane.showOptionDialog(MainFrame.this,
                    "Επιλέξτε αν είστε User ή Admin",
                    "Επιλογή Ρόλου",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,
                    null, options, options[0]);

            if (choice != -1) {
                // Ανοίγουμε την φόρμα εγγραφής με βάση την επιλογή (User ή Admin)
                String role = (choice == 0) ? "User" : "Admin";
                new RegisterFrame(userDetermine, role);
                dispose(); // Κλείσιμο του παραθύρου Main
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        UserDetermine userDetermine = new UserDetermine();

        // Φόρτωση χρηστών από το αρχείο
        userDetermine.loadUsersFromFile("users.txt");
        System.out.println("Users loaded successfully.");

        // Εκκίνηση GUI
        SwingUtilities.invokeLater(() -> new MainFrame(userDetermine));
    }

}