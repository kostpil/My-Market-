package gui;

import api.Product;
import api.ShoppingCart;
import api.UserDetermine;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class CustomerGUI extends JFrame {
    private UserDetermine userDetermine;  // Για αναζήτηση προϊόντων
    private ShoppingCart shoppingCart;   // Για διαχείριση καλαθιού

    public CustomerGUI(UserDetermine userDetermine) {
        this.userDetermine = userDetermine;
        this.shoppingCart = new ShoppingCart();

        // Ρύθμιση παραθύρου
        setTitle("Customer Panel");
        setSize(400, 500); // Μικρότερο μέγεθος για να ταιριάζει με το admin
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null); // Τοποθέτηση στο κέντρο της οθόνης

        // Δημιουργία κύριου πάνελ
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Κενά περιθώρια

        // Ετικέτα καλωσορίσματος
        JLabel welcomeLabel = new JLabel("CUSTOMER PANEL", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 20));
        welcomeLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0)); // Κενά πάνω και κάτω
        mainPanel.add(welcomeLabel, BorderLayout.NORTH);

        // Πάνελ για κουμπιά λειτουργιών
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton searchProductButton = new JButton("Αναζήτηση Προϊόντων");
        JButton viewCartButton = new JButton("Προβολή Καλαθιού");
        JButton viewOrderHistoryButton = new JButton("Ιστορικό Παραγγελιών");

        // Προσθήκη κουμπιών στο πάνελ
        buttonPanel.add(createButtonPanel(searchProductButton));
        buttonPanel.add(createButtonPanel(viewCartButton));
        buttonPanel.add(createButtonPanel(viewOrderHistoryButton));

        mainPanel.add(buttonPanel, BorderLayout.CENTER);

        // Ενεργοποίηση λειτουργιών
        searchProductButton.addActionListener(e -> searchProducts());
        viewCartButton.addActionListener(e -> viewCart());
        viewOrderHistoryButton.addActionListener(e -> viewOrderHistory());

        // Κουμπί αποσύνδεσης
        JButton logoutButton = new JButton("Αποσύνδεση");
        logoutButton.setFont(new Font("Arial", Font.PLAIN, 12));
        logoutButton.setBackground(Color.LIGHT_GRAY); // Λεπτό φόντο
        logoutButton.setFocusPainted(false); // Αφαίρεση περιγράμματος εστίασης
        logoutButton.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10)); // Περίγραμμα

        logoutButton.addActionListener(e -> {
            userDetermine.logout();
            JOptionPane.showMessageDialog(this, "Έχετε αποσυνδεθεί.");
            new MainFrame(userDetermine).setVisible(true);
            dispose(); // Κλείσιμο του CustomerGUI
        });

        JPanel logoutPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        logoutPanel.add(logoutButton);
        mainPanel.add(logoutPanel, BorderLayout.SOUTH);

        // Προσθήκη του πάνελ στο παράθυρο
        add(mainPanel);

        setVisible(true);
    }

    // Δημιουργεί ένα πάνελ για να τοποθετεί κάθε κουμπί με κενά γύρω του
    private JPanel createButtonPanel(JButton button) {
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(200, 40)); // Όριο στο μέγεθος των κουμπιών
        button.setFont(new Font("Arial", Font.PLAIN, 14));
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(button);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0)); // Κενά πάνω και κάτω
        return panel;
    }

    // Μέθοδος για αναζήτηση προϊόντων
    private void searchProducts() {
        String[] options = {"Αναζήτηση με Τίτλο", "Αναζήτηση με Κατηγορία", "Αναζήτηση με Υποκατηγορία"};
        int choice = JOptionPane.showOptionDialog(this,
                "Επιλέξτε τον τύπο αναζήτησης",
                "Αναζήτηση Προϊόντων",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,
                null, options, options[0]);

        String query = "";
        String searchType = "";  // Προσθήκη αυτής της μεταβλητής για τον τύπο αναζήτησης

        if (choice == 0) {
            query = JOptionPane.showInputDialog("Εισάγετε τίτλο προϊόντος:");
            searchType = "title"; // Επιλέγουμε το "title" για την αναζήτηση
        } else if (choice == 1) {
            query = JOptionPane.showInputDialog("Εισάγετε κατηγορία προϊόντος:");
            searchType = "category"; // Επιλέγουμε το "category" για την αναζήτηση
        } else if (choice == 2) {
            query = JOptionPane.showInputDialog("Εισάγετε υποκατηγορία προϊόντος:");
            searchType = "subcategory"; // Επιλέγουμε το "subcategory" για την αναζήτηση
        }

        if (query != null && !query.trim().isEmpty()) {
            List<Product> matchingProducts = userDetermine.searchMatchingProducts(searchType, query.trim());
            if (matchingProducts.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Δεν βρέθηκαν προϊόντα.");
            } else {
                displayProductsWithAddToCartOption(matchingProducts);
            }
        }
    }

    // Εμφάνιση προϊόντων με επιλογή προσθήκης στο καλάθι
    private void displayProductsWithAddToCartOption(List<Product> products) {
        JPanel productPanel = new JPanel();
        productPanel.setLayout(new BoxLayout(productPanel, BoxLayout.Y_AXIS));

        for (Product product : products) {
            JPanel singleProductPanel = new JPanel(new BorderLayout());
            JTextArea productInfo = new JTextArea(product.toString());
            productInfo.setEditable(false);
            singleProductPanel.add(new JScrollPane(productInfo), BorderLayout.CENTER);

            JButton addToCartButton = new JButton("Προσθήκη στο Καλάθι");
            addToCartButton.addActionListener(e -> addToCart(product));
            singleProductPanel.add(addToCartButton, BorderLayout.SOUTH);

            productPanel.add(singleProductPanel);
            productPanel.add(Box.createVerticalStrut(10)); // Κενό μεταξύ προϊόντων
        }

        JScrollPane scrollPane = new JScrollPane(productPanel);
        scrollPane.setPreferredSize(new Dimension(500, 300));

        JOptionPane.showMessageDialog(this, scrollPane, "Αποτελέσματα Αναζήτησης", JOptionPane.INFORMATION_MESSAGE);
    }

    // Προσθήκη προϊόντος στο καλάθι
    private void addToCart(Product product) {
        String quantityStr = JOptionPane.showInputDialog("Εισάγετε ποσότητα για το προϊόν: " + product.getTitle());
        if (quantityStr != null && !quantityStr.trim().isEmpty()) {
            try {
                double quantity = Double.parseDouble(quantityStr);
                if (quantity <= 0) {
                    JOptionPane.showMessageDialog(this, "Η ποσότητα πρέπει να είναι θετική.");
                } else if (quantity > product.getQuantity()) {
                    JOptionPane.showMessageDialog(this, "Δεν υπάρχει αρκετό απόθεμα.");
                } else {
                    shoppingCart.addProduct(product, quantity);
                    JOptionPane.showMessageDialog(this, "Το προϊόν προστέθηκε στο καλάθι.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Μη έγκυρη ποσότητα.");
            }
        }
    }

    // Προβολή καλαθιού
    private void viewCart() {
        if (shoppingCart.getCart().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Το καλάθι είναι άδειο.");
            return;
        }

        JPanel cartPanel = new JPanel();
        cartPanel.setLayout(new BoxLayout(cartPanel, BoxLayout.Y_AXIS));

        for (Map.Entry<Product, Double> entry : shoppingCart.getCart().entrySet()) {
            Product product = entry.getKey();
            double quantity = entry.getValue();

            JTextArea productInfo = new JTextArea("Προϊόν: " + product.getTitle() +
                    "\nΠοσότητα: " + quantity +
                    "\nΚόστος: " + (quantity * product.getPrice()) + "€\n");
            productInfo.setEditable(false);

            JButton deleteButton = new JButton("Διαγραφή");
            deleteButton.addActionListener(e -> {
                shoppingCart.deleteProduct(product);
                JOptionPane.showMessageDialog(this, "Το προϊόν διαγράφηκε από το καλάθι.");
                viewCart(); // Επαναφόρτωση καλαθιού
            });

            JButton updateButton = new JButton("Αλλαγή Ποσότητας");
            updateButton.addActionListener(e -> updateCartQuantity(product));

            JPanel buttonPanel = new JPanel(new FlowLayout());
            buttonPanel.add(deleteButton);
            buttonPanel.add(updateButton);

            JPanel singleProductPanel = new JPanel(new BorderLayout());
            singleProductPanel.add(new JScrollPane(productInfo), BorderLayout.CENTER);
            singleProductPanel.add(buttonPanel, BorderLayout.SOUTH);

            cartPanel.add(singleProductPanel);
            cartPanel.add(Box.createVerticalStrut(10));
        }

        double totalCost = shoppingCart.calculateTotalCost();
        JLabel totalCostLabel = new JLabel("Συνολικό Κόστος: " + totalCost + "€");

        JButton checkoutButton = new JButton("Ολοκλήρωση Παραγγελίας");
        checkoutButton.addActionListener(e -> checkout());

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(totalCostLabel, BorderLayout.WEST);
        bottomPanel.add(checkoutButton, BorderLayout.EAST);

        cartPanel.add(bottomPanel);

        JScrollPane scrollPane = new JScrollPane(cartPanel);
        scrollPane.setPreferredSize(new Dimension(500, 300));

        JOptionPane.showMessageDialog(this, scrollPane, "Το Καλάθι σας", JOptionPane.INFORMATION_MESSAGE);
    }

    // Ενημέρωση ποσότητας προϊόντος στο καλάθι
    private void updateCartQuantity(Product product) {
        String quantityStr = JOptionPane.showInputDialog("Εισάγετε νέα ποσότητα για το προϊόν: " + product.getTitle());
        if (quantityStr != null && !quantityStr.trim().isEmpty()) {
            try {
                double quantity = Double.parseDouble(quantityStr);
                if (quantity <= 0) {
                    JOptionPane.showMessageDialog(this, "Η ποσότητα πρέπει να είναι θετική.");
                } else if (quantity > product.getQuantity()) {
                    JOptionPane.showMessageDialog(this, "Δεν υπάρχει αρκετό απόθεμα.");
                } else {
                    shoppingCart.updateProductQuantity(product, quantity);
                    JOptionPane.showMessageDialog(this, "Η ποσότητα ενημερώθηκε.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Μη έγκυρη ποσότητα.");
            }
        }
    }

    // Ολοκλήρωση παραγγελίας
    private void checkout() {
        if (shoppingCart.getCart().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Το καλάθι είναι άδειο.");
            return;
        }

        // Επιβεβαίωση παραγγελίας
        int confirm = JOptionPane.showConfirmDialog(this, "Θέλετε να ολοκληρώσετε την παραγγελία;",
                "Ολοκλήρωση Παραγγελίας", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            shoppingCart.checkout();  // Εκκαθάριση καλαθιού και ενημέρωση προϊόντων
            JOptionPane.showMessageDialog(this, "Η παραγγελία ολοκληρώθηκε.");
        }
    }

    // Προβολή ιστορικού παραγγελιών
    private void viewOrderHistory() {
        JOptionPane.showMessageDialog(this, "Λειτουργία προβολής ιστορικού παραγγελιών δεν υλοποιήθηκε ακόμα.");
        // Εδώ μπορείς να εμφανίσεις παραγγελίες από το ShoppingCart αν κρατάς ιστορικό.
    }
}