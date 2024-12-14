package gui;

import api.Product;
import api.UserDetermine;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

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

        // Κουμπί για την αναζήτηση προϊόντων
        JButton searchProductButton = new JButton("Αναζήτηση Προϊόντων");

        buttonPanel.add(addProductButton);
        buttonPanel.add(editProductButton);
        buttonPanel.add(viewStatsButton);
        buttonPanel.add(searchProductButton);

        panel.add(buttonPanel, BorderLayout.CENTER);

        // Προσθήκη κουμπιών στο παράθυρο
        add(panel);

        // Ενεργοποίηση κουμπιών
        addProductButton.addActionListener(e -> addProduct());
        editProductButton.addActionListener(e -> editProduct());
        viewStatsButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Λειτουργία προβολής στατιστικών δεν υλοποιήθηκε ακόμα.");
        });

        // Λειτουργία αναζήτησης προϊόντων (με εμφάνιση των 3 τύπων αναζήτησης)
        searchProductButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String[] options = {"Αναζήτηση με Τίτλο", "Αναζήτηση με Κατηγορία", "Αναζήτηση με Υποκατηγορία"};
                int choice = JOptionPane.showOptionDialog(AdminGUI.this,
                        "Επιλέξτε τον τύπο αναζήτησης",
                        "Επιλογή τύπου αναζήτησης",
                        JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,
                        null, options, options[0]);

                if (choice == 0) { // Αν επέλεξε "Αναζήτηση με τίτλο"
                    String searchQuery = JOptionPane.showInputDialog("Εισάγετε το όνομα του προϊόντος για αναζήτηση:");
                    if (searchQuery != null && !searchQuery.trim().isEmpty()) {
                        String result = userDetermine.searchProducts(searchQuery.trim(), "", "");
                        JOptionPane.showMessageDialog(null, result.isEmpty() ? "Δεν βρέθηκαν προϊόντα με αυτό το όνομα." : result);
                    } else {
                        JOptionPane.showMessageDialog(null, "Η αναζήτηση ακυρώθηκε.");
                    }
                } else if (choice == 1) { // Αν επέλεξε "Αναζήτηση με κατηγορία"
                    searchByCategory();
                } else if (choice == 2) { // Αν επέλεξε "Αναζήτηση με υποκατηγορία"
                    searchBySubcategory();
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

    // Λειτουργία αναζήτησης με κατηγορία
    private void searchByCategory() {
        JTextField categoryField = new JTextField();
        JPanel categoryPanel = new JPanel(new GridLayout(2, 1));
        categoryPanel.add(new JLabel("Εισάγετε Κατηγορία:"));
        categoryPanel.add(categoryField);

        int result = JOptionPane.showConfirmDialog(this, categoryPanel, "Αναζήτηση με Κατηγορία", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            String category = categoryField.getText().trim();
            String resultText = userDetermine.searchProducts("", category, "");
            JOptionPane.showMessageDialog(null, resultText.isEmpty() ? "Δεν βρέθηκαν προϊόντα σε αυτή την κατηγορία." : resultText);
        }
    }

    // Λειτουργία αναζήτησης με υποκατηγορία
    private void searchBySubcategory() {
        JTextField subcategoryField = new JTextField();
        JPanel subcategoryPanel = new JPanel(new GridLayout(2, 1));
        subcategoryPanel.add(new JLabel("Εισάγετε Υποκατηγορία:"));
        subcategoryPanel.add(subcategoryField);

        int result = JOptionPane.showConfirmDialog(this, subcategoryPanel, "Αναζήτηση με Υποκατηγορία", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            String subcategory = subcategoryField.getText().trim();
            String resultText = userDetermine.searchProducts("", "", subcategory);
            JOptionPane.showMessageDialog(null, resultText.isEmpty() ? "Δεν βρέθηκαν προϊόντα σε αυτή την υποκατηγορία." : resultText);
        }
    }

    // Λειτουργία προσθήκης προϊόντος
    private void addProduct() {
        JTextField titleField = new JTextField();
        JTextField descriptionField = new JTextField();
        JTextField categoryField = new JTextField();
        JTextField subcategoryField = new JTextField();
        JTextField priceField = new JTextField();
        JTextField quantityField = new JTextField();

        JPanel addProductPanel = new JPanel(new GridLayout(6, 2));
        addProductPanel.add(new JLabel("Τίτλος:"));
        addProductPanel.add(titleField);
        addProductPanel.add(new JLabel("Περιγραφή:"));
        addProductPanel.add(descriptionField);
        addProductPanel.add(new JLabel("Κατηγορία:"));
        addProductPanel.add(categoryField);
        addProductPanel.add(new JLabel("Υποκατηγορία:"));
        addProductPanel.add(subcategoryField);
        addProductPanel.add(new JLabel("Τιμή:"));
        addProductPanel.add(priceField);
        addProductPanel.add(new JLabel("Ποσότητα:"));
        addProductPanel.add(quantityField);

        int result = JOptionPane.showConfirmDialog(this, addProductPanel, "Προσθήκη Νέου Προϊόντος", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                String title = titleField.getText();
                String description = descriptionField.getText();
                String category = categoryField.getText();
                String subcategory = subcategoryField.getText();
                double price = Double.parseDouble(priceField.getText().replace(",", "."));
                double quantity = Double.parseDouble(quantityField.getText().replace(",", "."));

                Product newProduct = new Product(title, description, category, subcategory, price, quantity);
                userDetermine.addProduct(newProduct); // Προσθήκη του προϊόντος
                JOptionPane.showMessageDialog(this, "Το προϊόν προστέθηκε επιτυχώς!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Σφάλμα κατά την προσθήκη του προϊόντος.");
            }
        }
    }

    // Λειτουργία επεξεργασίας προϊόντος
    private void editProduct() {
        String productTitle = JOptionPane.showInputDialog(this, "Εισάγετε το όνομα του προϊόντος για επεξεργασία:");
        if (productTitle == null || productTitle.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Η επεξεργασία ακυρώθηκε.");
            return;
        }

        Product foundProduct = null;
        for (Product product : userDetermine.getProducts()) { // Χρησιμοποιούμε την getProducts() για την αναζήτηση
            if (product.getTitle().equalsIgnoreCase(productTitle.trim())) {
                foundProduct = product;
                break;
            }
        }

        if (foundProduct != null) {
            // Δημιουργία των πεδίων για την επεξεργασία
            JTextField titleField = new JTextField(foundProduct.getTitle());
            JTextField descriptionField = new JTextField(foundProduct.getDescription());
            JTextField categoryField = new JTextField(foundProduct.getCategory());
            JTextField subcategoryField = new JTextField(foundProduct.getSubcategory());
            JTextField priceField = new JTextField(String.valueOf(foundProduct.getPrice()));
            JTextField quantityField = new JTextField(String.valueOf(foundProduct.getQuantity()));

            // Δημιουργία πίνακα για την εισαγωγή των δεδομένων
            JPanel editProductPanel = new JPanel(new GridLayout(7, 2)); // Αυξήσαμε σε 7 για τα 7 πεδία
            editProductPanel.add(new JLabel("Τίτλος:"));
            editProductPanel.add(titleField);
            editProductPanel.add(new JLabel("Περιγραφή:"));
            editProductPanel.add(descriptionField);
            editProductPanel.add(new JLabel("Κατηγορία:"));
            editProductPanel.add(categoryField);
            editProductPanel.add(new JLabel("Υποκατηγορία:"));
            editProductPanel.add(subcategoryField);
            editProductPanel.add(new JLabel("Τιμή:"));
            editProductPanel.add(priceField);
            editProductPanel.add(new JLabel("Ποσότητα:"));
            editProductPanel.add(quantityField);

            int result = JOptionPane.showConfirmDialog(this, editProductPanel, "Επεξεργασία Προϊόντος", JOptionPane.OK_CANCEL_OPTION);
            if (result == JOptionPane.OK_OPTION) {
                try {
                    // Ενημέρωση των πεδίων του προϊόντος
                    foundProduct.setTitle(titleField.getText());
                    foundProduct.setDescription(descriptionField.getText());
                    foundProduct.setCategory(categoryField.getText());
                    foundProduct.setSubcategory(subcategoryField.getText());
                    foundProduct.setPrice(Double.parseDouble(priceField.getText().replace(",", ".")));
                    foundProduct.setQuantity(Double.parseDouble(quantityField.getText().replace(",", ".")));

                    // Ενημέρωση του προϊόντος στην εφαρμογή
                    JOptionPane.showMessageDialog(this, "Το προϊόν ενημερώθηκε!");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Σφάλμα κατά την επεξεργασία.");
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Το προϊόν δεν βρέθηκε.");
        }
    }
}