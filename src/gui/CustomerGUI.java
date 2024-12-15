package gui;

import api.Product;
import api.UserDetermine;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CustomerGUI extends JFrame {
    private UserDetermine userDetermine;
    private Map<Product, Double> cart; // Καλάθι προϊόντων με ποσότητα

    public CustomerGUI(UserDetermine userDetermine) {
        this.userDetermine = userDetermine;
        this.cart = new HashMap<>();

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

        // Ενεργοποίηση κουμπιών
        searchProductButton.addActionListener(e -> searchProducts());
        viewCartButton.addActionListener(e -> displayCart());
        viewOrderHistoryButton.addActionListener(e -> JOptionPane.showMessageDialog(this, "Λειτουργία προβολής ιστορικού παραγγελιών δεν υλοποιήθηκε ακόμα."));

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

    // Λειτουργία Αναζήτησης Προϊόντων
    private void searchProducts() {
        String[] options = {"Αναζήτηση με Τίτλο", "Αναζήτηση με Κατηγορία", "Αναζήτηση με Υποκατηγορία"};
        int choice = JOptionPane.showOptionDialog(this,
                "Επιλέξτε τον τύπο αναζήτησης",
                "Αναζήτηση Προϊόντων",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,
                null, options, options[0]);

        String title = "", category = "", subcategory = "";

        if (choice == 0) {
            title = JOptionPane.showInputDialog(this, "Εισάγετε τον τίτλο του προϊόντος:");
        } else if (choice == 1) {
            category = JOptionPane.showInputDialog(this, "Εισάγετε την κατηγορία του προϊόντος:");
        } else if (choice == 2) {
            subcategory = JOptionPane.showInputDialog(this, "Εισάγετε την υποκατηγορία του προϊόντος:");
        }

        // Χρήση της νέας μεθόδου για αναζήτηση
        List<Product> matchingProducts = userDetermine.searchMatchingProducts(title, category, subcategory);

        // Εμφάνιση αποτελεσμάτων
        displaySearchResults(matchingProducts);
    }
    // Εμφάνιση Αποτελεσμάτων Αναζήτησης με Επιλογή Προσθήκης στο Καλάθι
    // Εμφάνιση Αποτελεσμάτων Αναζήτησης με Επιλογή Προσθήκης στο Καλάθι
    private void displaySearchResults(List<Product> matchingProducts) {
        if (matchingProducts.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Δεν βρέθηκαν προϊόντα.");
            return;
        }

        // Δημιουργία πάνελ για τα αποτελέσματα
        JPanel resultsPanel = new JPanel();
        resultsPanel.setLayout(new BoxLayout(resultsPanel, BoxLayout.Y_AXIS)); // Κατακόρυφη διάταξη

        // Στυλ για κάθε προϊόν
        for (Product product : matchingProducts) {
            JPanel productPanel = new JPanel(); // Ξεχωριστό πάνελ για κάθε προϊόν
            productPanel.setLayout(new BoxLayout(productPanel, BoxLayout.Y_AXIS));
            productPanel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1)); // Περιγράμματα

            // Προσθήκη πληροφοριών προϊόντος σε ξεχωριστές γραμμές
            JLabel titleLabel = new JLabel("Τίτλος: " + product.getTitle());
            JLabel categoryLabel = new JLabel("Κατηγορία: " + product.getCategory());
            JLabel subcategoryLabel = new JLabel("Υποκατηγορία: " + product.getSubcategory());
            JLabel priceLabel = new JLabel("Τιμή: " + product.getPrice() + "€");
            JLabel quantityLabel = new JLabel("Διαθέσιμη Ποσότητα: " + (int) product.getQuantity());

            // Κουμπί για προσθήκη στο καλάθι
            JButton addToCartButton = new JButton("Προσθήκη στο Καλάθι");
            addToCartButton.addActionListener(e -> addToCart(product)); // Προσθήκη στο καλάθι

            // Προσθήκη στοιχείων στο productPanel
            productPanel.add(titleLabel);
            productPanel.add(categoryLabel);
            productPanel.add(subcategoryLabel);
            productPanel.add(priceLabel);
            productPanel.add(quantityLabel);
            productPanel.add(addToCartButton);

            // Κενό μεταξύ των προϊόντων
            productPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            // Προσθήκη του productPanel στο resultsPanel
            resultsPanel.add(productPanel);
        }

        // Τελικό ScrollPane για την προβολή των προϊόντων
        JScrollPane scrollPane = new JScrollPane(resultsPanel);
        scrollPane.setPreferredSize(new Dimension(500, 400));

        JOptionPane.showMessageDialog(this, scrollPane, "Αποτελέσματα Αναζήτησης", JOptionPane.INFORMATION_MESSAGE);
    }

    // Προσθήκη στο Καλάθι
    private void addToCart(Product product) {
        String quantityStr = JOptionPane.showInputDialog(this, "Εισάγετε την ποσότητα που θέλετε να προσθέσετε:");
        if (quantityStr != null && !quantityStr.trim().isEmpty()) {
            try {
                double quantity = Double.parseDouble(quantityStr);
                if (quantity <= 0 || quantity > product.getQuantity()) {
                    JOptionPane.showMessageDialog(this, "Η ποσότητα δεν είναι έγκυρη ή υπερβαίνει τη διαθεσιμότητα.");
                } else {
                    cart.put(product, cart.getOrDefault(product, 0.0) + quantity);
                    product.setQuantity(product.getQuantity() - quantity); // Μείωση της διαθεσιμότητας
                    JOptionPane.showMessageDialog(this, "Το προϊόν προστέθηκε στο καλάθι.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Παρακαλώ εισάγετε έγκυρο αριθμό.");
            }
        }
    }
    private void viewOrderHistory() {
        // Εμφάνιση του ιστορικού παραγγελιών
        String orderHistory = userDetermine.getOrderHistory().viewOrders();
        JOptionPane.showMessageDialog(this, orderHistory, "Ιστορικό Παραγγελιών", JOptionPane.INFORMATION_MESSAGE);
    }

    // Εμφάνιση Καλαθιού
    private void displayCart() {
        if (cart.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Το καλάθι σας είναι άδειο.");
            return;
        }

        StringBuilder cartDetails = new StringBuilder("Περιεχόμενα Καλαθιού:\n\n");
        for (Map.Entry<Product, Double> entry : cart.entrySet()) {
            cartDetails.append(entry.getKey().getTitle())
                    .append(" - Ποσότητα: ").append(entry.getValue()).append("\n");
        }

        JTextArea textArea = new JTextArea(cartDetails.toString());
        textArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(500, 300));

        JOptionPane.showMessageDialog(this, scrollPane, "Καλάθι", JOptionPane.INFORMATION_MESSAGE);
    }
}