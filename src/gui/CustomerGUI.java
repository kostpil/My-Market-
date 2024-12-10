package gui;

import api.UserDetermine;

import javax.swing.*;
import java.awt.*;

/**
 * CustomerGUI: Φόρμα για πελάτες.
 */
public class CustomerGUI extends JFrame {
    private UserDetermine userDetermine;

    public CustomerGUI(UserDetermine userDetermine) {
        this.userDetermine = userDetermine;

        // Ρύθμιση παραθύρου
        setTitle("Customer Panel");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null); // Τοποθέτηση στο κέντρο της οθόνης

        // Δημιουργία πάνελ
        JPanel panel = new JPanel(new BorderLayout());

        // Ετικέτα καλωσορίσματος
        JLabel welcomeLabel = new JLabel("Καλωσορίσατε στο Customer Panel", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(welcomeLabel, BorderLayout.NORTH);

        // Προσθήκη λειτουργιών (π.χ., κουμπιά για αναζήτηση προϊόντων)
        JPanel buttonPanel = new JPanel(new FlowLayout());

        JButton searchProductButton = new JButton("Αναζήτηση Προϊόντων");
        JButton viewCartButton = new JButton("Προβολή Καλαθιού");
        JButton viewOrderHistoryButton = new JButton("Ιστορικό Παραγγελιών");

        buttonPanel.add(searchProductButton);
        buttonPanel.add(viewCartButton);
        buttonPanel.add(viewOrderHistoryButton);

        panel.add(buttonPanel, BorderLayout.CENTER);

        // Προσθήκη κουμπιών στο παράθυρο
        add(panel);

        // Ενεργοποίηση κουμπιών (π.χ., άνοιγμα φόρμας αναζήτησης προϊόντων)
        searchProductButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Λειτουργία αναζήτησης προϊόντων δεν υλοποιήθηκε ακόμα.");
            // new SearchProductFrame(userDetermine).setVisible(true); // Παράδειγμα
        });

        viewCartButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Λειτουργία προβολής καλαθιού δεν υλοποιήθηκε ακόμα.");
            // new CartFrame(userDetermine).setVisible(true); // Παράδειγμα
        });

        viewOrderHistoryButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Λειτουργία προβολής ιστορικού παραγγελιών δεν υλοποιήθηκε ακόμα.");
            // new OrderHistoryFrame(userDetermine).setVisible(true); // Παράδειγμα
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

    public CustomerGUI() {

    }
}