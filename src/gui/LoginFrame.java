package gui;

import api.UserDetermine;
import api.User;

import javax.swing.*;
import java.awt.*;

// Κλάση για το παράθυρο σύνδεσης χρήστη
public class LoginFrame extends JFrame {
    private final UserDetermine userDetermine; // Αντικείμενο για τη διαχείριση χρηστών

    // Κατασκευαστής της κλάσης
    public LoginFrame(UserDetermine userDetermine) {
        this.userDetermine = userDetermine;

        // Ρυθμίσεις παραθύρου
        setTitle("Σύνδεση Χρήστη"); // Ορισμός τίτλου παραθύρου
        setSize(300, 200); // Ορισμός μεγέθους παραθύρου
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Ενέργεια κατά το κλείσιμο του παραθύρου
        setLocationRelativeTo(null); // Τοποθέτηση του παραθύρου στο κέντρο της οθόνης

        // Δημιουργία πάνελ με GridLayout για στοίχιση στοιχείων
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10)); // 3 γραμμές, 2 στήλες, 10px περιθώριο
        add(panel, BorderLayout.CENTER); // Προσθήκη πάνελ στο κέντρο του παραθύρου

        // Δημιουργία ετικετών και πεδίων εισαγωγής
        JLabel usernameLabel = new JLabel("Username:");
        JTextField usernameField = new JTextField();
        JLabel passwordLabel = new JLabel("Password:");
        JPasswordField passwordField = new JPasswordField();

        // Δημιουργία κουμπιών σύνδεσης και ακύρωσης
        JButton loginButton = new JButton("Σύνδεση");
        JButton cancelButton = new JButton("Ακύρωση");

        // Προσθήκη στοιχείων στο πάνελ
        panel.add(usernameLabel);
        panel.add(usernameField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(loginButton);
        panel.add(cancelButton);

        // Ενέργεια κατά το πάτημα του κουμπιού σύνδεσης
        loginButton.addActionListener(e -> {
            // Ανάγνωση εισαγωγής από τα πεδία
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();

            // Ενέργεια σύνδεσης
            User loggedInUser = userDetermine.login(username, password);
            if (loggedInUser != null) {
                JOptionPane.showMessageDialog(this, "Επιτυχής σύνδεση!");
                // Άνοιγμα παραθύρου ανάλογα με το ρόλο του χρήστη
                if (loggedInUser.getRole().equalsIgnoreCase("Admin")) {
                    new AdminGUI(userDetermine).setVisible(true);
                } else {
                    new CustomerGUI(userDetermine).setVisible(true);
                }
                dispose(); // Κλείσιμο του παραθύρου σύνδεσης
            } else {
                // Μήνυμα σφάλματος αν τα διαπιστευτήρια είναι λανθασμένα
                JOptionPane.showMessageDialog(this, "Λανθασμένο username ή password.", "Σφάλμα", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Ενέργεια κατά το πάτημα του κουμπιού ακύρωσης
        cancelButton.addActionListener(e -> {
            dispose(); // Κλείσιμο παραθύρου σύνδεσης
            new MainFrame(userDetermine).setVisible(true); // Επιστροφή στο αρχικό παράθυρο
        });

        // Εμφάνιση παραθύρου
        setVisible(true);
    }
}