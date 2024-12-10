package gui;

import api.UserDetermine;

import javax.swing.*;
import java.awt.*;

/**
 * AdminGUI: Φόρμα για διαχειριστές.
 */
public class AdminGUI extends JFrame {
    private UserDetermine userDetermine;

    public AdminGUI() {
        this.userDetermine = userDetermine;

        // Ρύθμιση παραθύρου
        setTitle("Admin Panel");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null); // Τοποθέτηση στο κέντρο της οθόνης

        // Δημιουργία πάνελ
        JPanel panel = new JPanel(new BorderLayout());

        // Ετικέτα καλωσορίσματος
        JLabel welcomeLabel = new JLabel("Καλωσορίσατε στο Admin Panel", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(welcomeLabel, BorderLayout.NORTH);

        // Προσθήκη λειτουργιών (π.χ., κουμπιά για προσθήκη προϊόντων)
        JPanel buttonPanel = new JPanel(new FlowLayout());

        JButton addProductButton = new JButton("Προσθήκη Προϊόντος");
        JButton editProductButton = new JButton("Επεξεργασία Προϊόντος");
        JButton viewStatsButton = new JButton("Προβολή Στατιστικών");

        buttonPanel.add(addProductButton);
        buttonPanel.add(editProductButton);
        buttonPanel.add(viewStatsButton);

        panel.add(buttonPanel, BorderLayout.CENTER);

        // Προσθήκη κουμπιών στο παράθυρο
        add(panel);

        // Ενεργοποίηση κουμπιών (π.χ., άνοιγμα φόρμας προσθήκης προϊόντος)
        addProductButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Λειτουργία προσθήκης προϊόντος δεν υλοποιήθηκε ακόμα.");
            // new AddProductFrame(userDetermine).setVisible(true); // Παράδειγμα
        });

        editProductButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Λειτουργία επεξεργασίας προϊόντος δεν υλοποιήθηκε ακόμα.");
            // new EditProductFrame(userDetermine).setVisible(true); // Παράδειγμα
        });

        viewStatsButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Λειτουργία προβολής στατιστικών δεν υλοποιήθηκε ακόμα.");
            // new StatisticsFrame(userDetermine).setVisible(true); // Παράδειγμα
        });

        // Προσθήκη κουμπιού αποσύνδεσης
        JButton logoutButton = new JButton("Αποσύνδεση");
        panel.add(logoutButton, BorderLayout.SOUTH);

        logoutButton.addActionListener(e -> {
            userDetermine.logout();
            JOptionPane.showMessageDialog(this, "Έχετε αποσυνδεθεί.");
            new MainFrame(userDetermine).setVisible(true);
            dispose();
        });

        setVisible(true);
    }

    public AdminGUI(UserDetermine userDetermine) {
    }
}