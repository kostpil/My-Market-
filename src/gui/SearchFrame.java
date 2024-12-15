package gui;

import api.Product;
import api.UserDetermine;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class SearchFrame extends JFrame {
    private UserDetermine userDetermine;

    public SearchFrame(UserDetermine userDetermine) {
        this.userDetermine = userDetermine;

        // Ρύθμιση παραθύρου
        setTitle("Αναζήτηση Προϊόντων");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Δημιουργία πάνελ
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        add(panel, BorderLayout.CENTER);

        // Ετικέτες και πεδία εισαγωγής
        JLabel titleLabel = new JLabel("Τίτλος:");
        JTextField titleField = new JTextField();

        JLabel categoryLabel = new JLabel("Κατηγορία:");
        JComboBox<String> categoryComboBox = new JComboBox<>(new String[] { "Φρέσκα τρόφιμα", "Κατεψυγμένα τρόφιμα", "Προϊόντα ψυγείου" /* add all categories here */ });

        JButton searchButton = new JButton("Αναζήτηση");

        // Προσθήκη στοιχείων στο πάνελ
        panel.add(titleLabel);
        panel.add(titleField);
        panel.add(categoryLabel);
        panel.add(categoryComboBox);
        panel.add(searchButton);


// Λειτουργία αναζήτησης
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String searchQuery = JOptionPane.showInputDialog("Εισάγετε τον τίτλο του προϊόντος για αναζήτηση:");
                String categoryQuery = JOptionPane.showInputDialog("Εισάγετε την κατηγορία:");
                String subcategoryQuery = JOptionPane.showInputDialog("Εισάγετε την υποκατηγορία:");

                // Αναζήτηση προϊόντων με τίτλο, κατηγορία και υποκατηγορία
                String result = userDetermine.searchProducts(searchQuery.trim(), categoryQuery.trim(), subcategoryQuery.trim()).toString();
                JOptionPane.showMessageDialog(null, result.isEmpty() ? "Δεν βρέθηκαν προϊόντα με τα κριτήρια αυτά." : result);
            }
        });}}
