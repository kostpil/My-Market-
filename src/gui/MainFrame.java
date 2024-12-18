package gui;

import api.UserDetermine;

import javax.swing.*;
import java.awt.*;

// Κύρια κλάση για το αρχικό παράθυρο που παρέχει επιλογές Σύνδεσης ή Εγγραφής
public class MainFrame extends JFrame {
    private final UserDetermine userDetermine; // Αντικείμενο για τη διαχείριση χρηστών

    // Κατασκευαστής της κλάσης
    public MainFrame(UserDetermine userDetermine) {
        this.userDetermine = userDetermine;

        // Ρυθμίσεις παραθύρου
        setTitle("Login / Register"); // Ορισμός τίτλου παραθύρου
        setSize(300, 200); // Ορισμός μεγέθους παραθύρου
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Ορισμός ενέργειας κλεισίματος παραθύρου
        setLocationRelativeTo(null); // Το παράθυρο ανοίγει στο κέντρο της οθόνης

        // Δημιουργία του κύριου πάνελ
        JPanel panel = new JPanel();
        panel.setLayout(null); // Χρήση Absolute Layout για χειροκίνητη διάταξη
        add(panel); // Προσθήκη πάνελ στο παράθυρο

        // Δημιουργία και ρύθμιση της ετικέτας καλωσορίσματος
        JLabel welcomeLabel = new JLabel("Καλώς ήρθατε!", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 18)); // Ρύθμιση γραμματοσειράς
        welcomeLabel.setBounds(50, 10, 200, 25); // Ρύθμιση θέσης και μεγέθους
        panel.add(welcomeLabel); // Προσθήκη της ετικέτας στο πάνελ

        // Δημιουργία κουμπιών για Σύνδεση και Εγγραφή
        JButton loginButton = new JButton("Σύνδεση");
        JButton registerButton = new JButton("Εγγραφή");

        loginButton.setBounds(50, 50, 200, 30); // Ρύθμιση θέσης και μεγέθους για το κουμπί Σύνδεσης
        registerButton.setBounds(50, 100, 200, 30); // Ρύθμιση θέσης και μεγέθους για το κουμπί Εγγραφής

        panel.add(loginButton); // Προσθήκη κουμπιού Σύνδεσης στο πάνελ
        panel.add(registerButton); // Προσθήκη κουμπιού Εγγραφής στο πάνελ

        // Λειτουργία κουμπιού Σύνδεσης
        loginButton.addActionListener(e -> {
            new LoginFrame(userDetermine); // Άνοιγμα παραθύρου Σύνδεσης
            dispose(); // Κλείσιμο του παραθύρου Main
        });

        // Λειτουργία κουμπιού Εγγραφής
        registerButton.addActionListener(e -> {
            new RegisterFrame(userDetermine); // Άνοιγμα παραθύρου Εγγραφής
            dispose(); // Κλείσιμο του παραθύρου Main
        });

        // Εμφάνιση του παραθύρου
        setVisible(true);
    }

    // Κύρια μέθοδος εκκίνησης της εφαρμογής
    public static void main(String[] args) {
        UserDetermine userDetermine = new UserDetermine(); // Δημιουργία αντικειμένου UserDetermine
        SwingUtilities.invokeLater(() -> new MainFrame(userDetermine)); // Εκκίνηση του GUI στο event dispatch thread
    }
}