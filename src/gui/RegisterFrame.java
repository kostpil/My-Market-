package gui;

import api.UserDetermine;
import javax.swing.*;
import java.awt.*;

// Κλάση για τη δημιουργία παραθύρου εγγραφής πελάτη
public class RegisterFrame extends JFrame {
    // Κατασκευαστής της κλάσης που δέχεται ως παράμετρο το αντικείμενο UserDetermine
    public RegisterFrame(UserDetermine userDetermine) {
        // Ρυθμίσεις παραθύρου
        setTitle("Εγγραφή Πελάτη"); // Θέτει τον τίτλο του παραθύρου
        setSize(400, 300); // Ορίζει το μέγεθος του παραθύρου
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Ορίζει την ενέργεια κατά το κλείσιμο του παραθύρου
        setLocationRelativeTo(null); // Κάνει το παράθυρο να εμφανίζεται στο κέντρο της οθόνης

        // Δημιουργία κύριου πάνελ με GridLayout
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10)); // 5 γραμμές, 2 στήλες, 10px περιθώριο
        add(panel); // Προσθήκη του πάνελ στο παράθυρο

        // Δημιουργία ετικετών και πεδίων εισαγωγής
        JLabel firstNameLabel = new JLabel("Όνομα:");
        JTextField firstNameField = new JTextField();

        JLabel lastNameLabel = new JLabel("Επίθετο:");
        JTextField lastNameField = new JTextField();

        JLabel usernameLabel = new JLabel("Username:");
        JTextField usernameField = new JTextField();

        JLabel passwordLabel = new JLabel("Password:");
        JPasswordField passwordField = new JPasswordField();

        // Δημιουργία κουμπιών εγγραφής και ακύρωσης
        JButton registerButton = new JButton("Εγγραφή");
        JButton cancelButton = new JButton("Ακύρωση");

        // Προσθήκη στοιχείων στο πάνελ
        panel.add(firstNameLabel);
        panel.add(firstNameField);
        panel.add(lastNameLabel);
        panel.add(lastNameField);
        panel.add(usernameLabel);
        panel.add(usernameField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(registerButton);
        panel.add(cancelButton);

        // Προσθήκη λειτουργίας στο κουμπί εγγραφής
        registerButton.addActionListener(e -> {
            // Ανάγνωση δεδομένων από τα πεδία εισαγωγής
            String firstName = firstNameField.getText().trim();
            String lastName = lastNameField.getText().trim();
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();

            // Έλεγχος για κενά πεδία
            if (firstName.isEmpty() || lastName.isEmpty() || username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Όλα τα πεδία είναι υποχρεωτικά!", "Σφάλμα", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Κλήση της μεθόδου registerCustomer για την εγγραφή του πελάτη
            if (userDetermine.registerCustomer(firstName, lastName, username, password)) {
                JOptionPane.showMessageDialog(this, "Η εγγραφή ήταν επιτυχής!");
                dispose(); // Κλείσιμο του παραθύρου εγγραφής
                new MainFrame(userDetermine).setVisible(true); // Άνοιγμα του κύριου παραθύρου
            } else {
                JOptionPane.showMessageDialog(this, "Το όνομα χρήστη υπάρχει ήδη!", "Σφάλμα", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Προσθήκη λειτουργίας στο κουμπί ακύρωσης
        cancelButton.addActionListener(e -> {
            dispose(); // Κλείσιμο του παραθύρου εγγραφής
            new MainFrame(userDetermine).setVisible(true); // Άνοιγμα του κύριου παραθύρου
        });

        // Εμφάνιση του παραθύρου
        setVisible(true);
    }
}