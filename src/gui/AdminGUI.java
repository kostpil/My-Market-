package gui;
import api.Product;
import api.UserDetermine;
import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;
import java.util.List;

public class AdminGUI extends JFrame {
    private final UserDetermine userDetermine;

    public AdminGUI(UserDetermine userDetermine) {
        this.userDetermine = userDetermine;
        // Λίστα προϊόντων
        // Λαμβάνουμε τη λίστα προϊόντων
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
        viewStatsButton.addActionListener(e -> showStatistics());
        searchProductButton.addActionListener(e -> searchProducts());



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
    private void showMostPopularProducts() {
        Map<String, Set<String>> productOrderFrequency = new HashMap<>();

        // Διαβάζουμε τα αρχεία ιστορικού παραγγελιών για όλους τους χρήστες
        File dir = new File("order_history");
        File[] files = dir.listFiles((dir1, filename) -> filename.startsWith("order_history_") && filename.endsWith(".txt"));

        if (files == null || files.length == 0) {
            JOptionPane.showMessageDialog(this, "Δεν υπάρχουν αρχεία ιστορικού.");
            return;
        }

        for (File file : files) {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                String productName = "";
                Set<String> orderIds = new HashSet<>(); // Χρησιμοποιούμε Set για να μην καταχωρήσουμε τις ίδιες παραγγελίες πολλές φορές

                while ((line = reader.readLine()) != null) {
                    if (line.startsWith("Προϊόν:")) {
                        productName = line.split(":")[1].trim();
                    }
                    if (line.startsWith("Ημερομηνία Παραγγελίας:")) {
                        String orderId = line.split(":")[1].trim();  // Αποθηκεύουμε την ημερομηνία για να υπολογίσουμε το μοναδικό ID παραγγελίας
                        orderIds.add(orderId);
                    }

                    if (!productName.isEmpty() && !orderIds.isEmpty()) {
                        productOrderFrequency.putIfAbsent(productName, new HashSet<>());
                        productOrderFrequency.get(productName).addAll(orderIds); // Αντί για την ποσότητα, μετράμε τις παραγγελίες
                    }
                }
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Σφάλμα κατά το άνοιγμα του αρχείου: " + file.getName());
            }
        }

        // Ταξινόμηση των προϊόντων με βάση τον αριθμό διαφορετικών παραγγελιών
        List<Map.Entry<String, Set<String>>> sortedProducts = new ArrayList<>(productOrderFrequency.entrySet());
        sortedProducts.sort((entry1, entry2) -> entry2.getValue().size() - entry1.getValue().size()); // Φθίνουσα σειρά

        // Εμφάνιση των πιο γνωστών προϊόντων
        JPanel productPanel = new JPanel();
        productPanel.setLayout(new BoxLayout(productPanel, BoxLayout.Y_AXIS));

        for (Map.Entry<String, Set<String>> entry : sortedProducts) {
            String product = entry.getKey();
            int frequency = entry.getValue().size();  // Το μέγεθος του set δίνει τον αριθμό των παραγγελιών για το προϊόν

            JTextArea productInfo = new JTextArea("Προϊόν: " + product +
                    "\nΦορές Προσθήκης: " + frequency + "\n\n");
            productInfo.setEditable(false);
            productPanel.add(new JScrollPane(productInfo));
        }

        JScrollPane scrollPane = new JScrollPane(productPanel);
        scrollPane.setPreferredSize(new Dimension(400, 300));
        JOptionPane.showMessageDialog(this, scrollPane, "Πιο Γνωστά Προϊόντα", JOptionPane.INFORMATION_MESSAGE);
    }

    // Εμφάνιση αποτελεσμάτων αναζήτησης με scroll bar
    private void displaySearchResults(String results) {
        JTextArea textArea = new JTextArea(results);
        textArea.setEditable(false);
        textArea.setWrapStyleWord(true);

        // Προσθήκη ScrollPane
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(500, 300));  // Ρυθμίστε το μέγεθος του scroll pane

        JOptionPane.showMessageDialog(null, scrollPane, "Αποτελέσματα Αναζήτησης", JOptionPane.INFORMATION_MESSAGE);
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
            if (category.isEmpty()) {
                displaySearchResults(userDetermine.searchProducts("", "", ""));  // Αν δεν υπάρχει κατηγορία, εμφάνιση όλων
            } else {
                displaySearchResults(userDetermine.searchProducts("", category, ""));
            }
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
            if (subcategory.isEmpty()) {
                displaySearchResults(userDetermine.searchProducts("", "", ""));  // Αν δεν υπάρχει υποκατηγορία, εμφάνιση όλων
            } else {
                displaySearchResults(userDetermine.searchProducts("", "", subcategory));
            }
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
                userDetermine.addProduct(newProduct);
                JOptionPane.showMessageDialog(this, "Το προϊόν προστέθηκε επιτυχώς!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Σφάλμα κατά την προσθήκη του προϊόντος.");
            }
        }
    }

    // Λειτουργία επεξεργασίας προϊόντος
    private void editProduct() {
        String productTitle = JOptionPane.showInputDialog(this, "Εισάγετε μέρος του τίτλου του προϊόντος για επεξεργασία:");
        if (productTitle == null || productTitle.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Η επεξεργασία ακυρώθηκε.");
            return;
        }

        // Δημιουργούμε μια λίστα με όλα τα προϊόντα που περιέχουν τον τίτλο
        List<Product> matchingProducts = new ArrayList<>();
        for (Product product : userDetermine.getProducts()) {
            if (product.getTitle().toLowerCase().contains(productTitle.trim().toLowerCase())) {
                matchingProducts.add(product);
            }
        }

        if (matchingProducts.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Δεν βρέθηκαν προϊόντα με αυτό τον τίτλο.");
            return;
        }

        // Αν βρέθηκαν προϊόντα, δημιουργούμε μια λίστα επιλογών για τον χρήστη
        JPanel productPanel = new JPanel();
        productPanel.setLayout(new BoxLayout(productPanel, BoxLayout.Y_AXIS));

        for (Product product : matchingProducts) {
            JButton editButton = new JButton("Επεξεργασία: " + product.getTitle());
            editButton.addActionListener(e -> editProductDetails(product));
            productPanel.add(editButton);
        }

        JScrollPane scrollPane = new JScrollPane(productPanel);
        scrollPane.setPreferredSize(new Dimension(500, 300));
        JOptionPane.showMessageDialog(this, scrollPane, "Επιλέξτε το προϊόν για επεξεργασία", JOptionPane.INFORMATION_MESSAGE);
    }
    private void searchProducts() {
        // Δημιουργία του panel για τα κουμπιά αναζήτησης
        JPanel searchPanel = new JPanel();
        searchPanel.setLayout(new BoxLayout(searchPanel, BoxLayout.Y_AXIS));

        // Δημιουργία κουμπιών για τις επιλογές αναζήτησης
        JButton titleSearchButton = new JButton("Αναζήτηση με Τίτλο");
        JButton categorySearchButton = new JButton("Αναζήτηση με Κατηγορία");
        JButton subcategorySearchButton = new JButton("Αναζήτηση με Υποκατηγορία");

        // Προσθήκη κουμπιών στο panel
        searchPanel.add(titleSearchButton);
        searchPanel.add(categorySearchButton);
        searchPanel.add(subcategorySearchButton);

        // Ενεργοποίηση της λειτουργίας για κάθε κουμπί
        titleSearchButton.addActionListener(e -> searchByTitle());
        categorySearchButton.addActionListener(e -> searchByCategory());
        subcategorySearchButton.addActionListener(e -> searchBySubcategory());

        // Εμφάνιση του διαλόγου με τα κουμπιά
        JOptionPane.showMessageDialog(this, searchPanel, "Επιλέξτε Τρόπο Αναζήτησης", JOptionPane.INFORMATION_MESSAGE);
    }

    private void searchByTitle() {
        JTextField titleField = new JTextField();
        JPanel titlePanel = new JPanel(new GridLayout(2, 1));
        titlePanel.add(new JLabel("Εισάγετε Τίτλο:"));
        titlePanel.add(titleField);

        int result = JOptionPane.showConfirmDialog(this, titlePanel, "Αναζήτηση με Τίτλο", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            String title = titleField.getText().trim();
            String searchResults = userDetermine.searchProducts(title, "", "");
            displaySearchResults(searchResults);
        }
    }
    private void editProductDetails(Product product) {
        JTextField titleField = new JTextField(product.getTitle());
        JTextField descriptionField = new JTextField(product.getDescription());
        JTextField categoryField = new JTextField(product.getCategory());
        JTextField subcategoryField = new JTextField(product.getSubcategory());
        JTextField priceField = new JTextField(String.valueOf(product.getPrice()));
        JTextField quantityField = new JTextField(String.valueOf(product.getQuantity()));

        JPanel editProductPanel = new JPanel(new GridLayout(7, 2));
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
                // Διαγραφή του παλιού προϊόντος από τη λίστα
                userDetermine.getProducts().remove(product);

                // Ενημέρωση του προϊόντος
                product.setTitle(titleField.getText());
                product.setDescription(descriptionField.getText());
                product.setCategory(categoryField.getText());
                product.setSubcategory(subcategoryField.getText());
                product.setPrice(Double.parseDouble(priceField.getText().replace(",", ".")));
                product.setQuantity(Double.parseDouble(quantityField.getText().replace(",", ".")));

                // Προσθήκη του ενημερωμένου προϊόντος στη λίστα
                userDetermine.addProduct(product);

                // Αποθήκευση των προϊόντων
                userDetermine.saveProductsToFile();

                JOptionPane.showMessageDialog(this, "Το προϊόν ενημερώθηκε επιτυχώς!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Σφάλμα κατά την επεξεργασία.");
            }
        }
    }
    private void showStatistics() {
        JPanel statsPanel = new JPanel(new GridLayout(2, 1));

        // Κουμπιά για τις στατιστικές λειτουργίες
        JButton unavailableProductsButton = new JButton("Μη Διαθέσιμα Προϊόντα");
        JButton popularProductsButton = new JButton("Πιο Γνωστά Προϊόντα");

        // Πατάμε το κουμπί για να δούμε τα μη διαθέσιμα προϊόντα
        unavailableProductsButton.addActionListener(e -> {
            // Εμφάνιση των μη διαθέσιμων προϊόντων (με ποσότητα 0)
            List<Product> unavailableProducts = new ArrayList<>();
            for (Product product : userDetermine.getProducts()) {
                if (product.getQuantity() == 0) {
                    unavailableProducts.add(product);
                }
            }

            if (unavailableProducts.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Δεν υπάρχουν μη διαθέσιμα προϊόντα.");
            } else {
                StringBuilder result = new StringBuilder("Μη διαθέσιμα προϊόντα:\n\n");
                for (Product product : unavailableProducts) {
                    result.append("Τίτλος: ").append(product.getTitle()).append("\n")
                            .append("Κατηγορία: ").append(product.getCategory()).append("\n")
                            .append("Υποκατηγορία: ").append(product.getSubcategory()).append("\n")
                            .append("Τιμή: ").append(product.getPrice()).append("€\n\n");
                }
                displaySearchResults(result.toString());
            }
        });

        // Πατάμε το κουμπί για να δούμε τα πιο γνωστά προϊόντα
        popularProductsButton.addActionListener(e -> showMostPopularProducts());

        // Προσθήκη κουμπιών στο panel
        statsPanel.add(unavailableProductsButton);
        statsPanel.add(popularProductsButton);

        // Εμφάνιση των στατιστικών
        JOptionPane.showMessageDialog(this, statsPanel, "Προβολή Στατιστικών", JOptionPane.INFORMATION_MESSAGE);
    }}