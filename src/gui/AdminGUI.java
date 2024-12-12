package gui;

import api.UserDetermine;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * AdminGUI: Φόρμα για διαχειριστές.
 */
public class AdminGUI extends JFrame {
    private UserDetermine userDetermine;

    public AdminGUI(UserDetermine userDetermine) {
        this.userDetermine = userDetermine;

        // Ρύθμιση παραθύρου
        setTitle("Admin Panel");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Τερματισμός προγράμματος όταν πατηθεί το X
        setLocationRelativeTo(null); // Τοποθέτηση στο κέντρο της οθόνης

        // Δημιουργία πάνελ
        JPanel panel = new JPanel(new BorderLayout());

        // Ετικέτα καλωσορίσματος
        JLabel welcomeLabel = new JLabel("ADMIN PANEL", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(welcomeLabel, BorderLayout.NORTH);

        // Προσθήκη λειτουργιών (π.χ., κουμπιά για προσθήκη προϊόντων)
        JPanel buttonPanel = new JPanel(new FlowLayout());

        JButton addProductButton = new JButton("Προσθήκη Προϊόντος");
        JButton editProductButton = new JButton("Επεξεργασία Προϊόντος");
        JButton viewStatsButton = new JButton("Προβολή Στατιστικών");
        JButton searchProductButton = new JButton("Αναζήτηση Προϊόντος");

        buttonPanel.add(addProductButton);
        buttonPanel.add(editProductButton);
        buttonPanel.add(viewStatsButton);
        buttonPanel.add(searchProductButton);

        panel.add(buttonPanel, BorderLayout.CENTER);

        // Προσθήκη κουμπιών στο παράθυρο
        add(panel);

        // Ενεργοποίηση κουμπιών (π.χ., άνοιγμα φόρμας προσθήκης προϊόντος)
        addProductButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Λειτουργία προσθήκης προϊόντος δεν υλοποιήθηκε ακόμα.");
        });

        editProductButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Λειτουργία επεξεργασίας προϊόντος δεν υλοποιήθηκε ακόμα.");
        });

        viewStatsButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Λειτουργία προβολής στατιστικών δεν υλοποιήθηκε ακόμα.");
        });

        // Λειτουργία αναζήτησης προϊόντων
        searchProductButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String searchQuery = JOptionPane.showInputDialog("Εισάγετε το όνομα του προϊόντος για αναζήτηση:");
                if (searchQuery != null && !searchQuery.trim().isEmpty()) {
                    // Χρήση μεθόδου userDetermine για αναζήτηση προϊόντων
                    String result = userDetermine.searchProducts(searchQuery.trim());
                    JOptionPane.showMessageDialog(null, result.isEmpty() ?
                            "Δεν βρέθηκαν προϊόντα με αυτό το όνομα." : result);
                } else {
                    JOptionPane.showMessageDialog(null, "Η αναζήτηση ακυρώθηκε.");
                }
            }
        });

        // Προσθήκη κουμπιού αποσύνδεσης
        JButton logoutButton = new JButton("Αποσύνδεση");
        panel.add(logoutButton, BorderLayout.SOUTH);

        logoutButton.addActionListener(e -> {
            userDetermine.logout(); // Αποσύνδεση χρήστη
            JOptionPane.showMessageDialog(this, "Έχετε αποσυνδεθεί.");
            new MainFrame(userDetermine).setVisible(true); // Επιστροφή στη βασική οθόνη
            dispose(); // Κλείσιμο παραθύρου AdminGUI
        });

        setVisible(true);
    }
}