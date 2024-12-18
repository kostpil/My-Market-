//ΕΤΟΙΜΑ ΤΑ ΣΧΟΛΙΑ ΓΙΑΖ
package api;

import api.Product;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime; // Χρησιμοποιούμε αυτή τη βιβλιοθήκη για να μπορεί ο πελάτης να δει την
// ημερομηνία παραγγελίας απο το OrderHistory
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ShoppingCart
{
    private final Map<Product, Double> cart;
    private LocalDateTime orderDate;

    public Map<Product, Double> getCart() { //getter
        return cart;
    }
    public void clear() {
        cart.clear();  // Διαγράφει όλα τα προϊόντα από το καλάθι
    }
    public void addProduct(Product product, double quantity) { //Χρειαζεται για καποιες απο τις αλλες κλασεις
        if (quantity <= 0) {
            System.out.println("Μη διαθέσιμη ποσότητα.");
            return;

        }//ενημερωνει την ποσοτητα του προιοντος
        cart.put(product, cart.getOrDefault(product, 0.0) + quantity);
        System.out.println("Προστέθηκαν " + quantity + " τεμάχια/κιλά " + product.getTitle() + " στο καλάθι.");
        calculateTotalCost();

    }
    public List<String> getCartDetails() {
        List<String> details = new ArrayList<>();
        for (Map.Entry<Product, Double> entry : cart.entrySet()) {
            Product product = entry.getKey();
            double quantity = entry.getValue();
            double cost = product.getPrice() * quantity;

            String detail = "Προϊόν: " + product.getTitle() + "\n" +
                    "Ποσότητα: " + quantity + "\n" +
                    "Κόστος: " + cost + " €\n";
            details.add(detail);
        }
        return details;
    }
    public ShoppingCart() //κατασκευαστης
    {
        cart = new HashMap<>();
    }

    public void deleteProduct(Product product){
        cart.remove(product);
    }
    //Ενημερωνει την ποσοτητα του προιοντος που προστιθεται στο καλαθι
    public void updateProductQuantity(Product product, double quantity) {
        if (cart.containsKey(product)) {
            // Ελέγχει τη διαθεσιμότητα του προϊόντος στην καθορισμένη ποσότητα
            //if (product.isAvailable(quantity)) {
            double currentQuantity = cart.get(product);
            double difference = quantity - currentQuantity;
            // Αν χρειάζεται, καλεί τη μέθοδο reduceQuantity από το προϊόν για να ενημερώσει την ποσότητα στον κατάλογο
            product.reduceQuantity(difference);
            cart.put(product, quantity);

        } else {
            throw new IllegalArgumentException("Δεν βρέθηκε το προιόν");
        }
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    } //επιστρεφει την ημερομηνια που πραγματοποιειται η παραγγελια
    public double calculateTotalCost() {
        double totalCost = 0;
        for (Map.Entry<Product, Double> entry : cart.entrySet()) {
            Product product = entry.getKey();
            double quantity = entry.getValue();
            totalCost += product.getPrice() * quantity;
        }
        return totalCost;
    }

    public List<String> Information() //μας δινει πληροφοριες για το προιον(ονομα,ποσοτητα,κοστος)
    {
        List<String> details = new ArrayList<>();
        for (Map.Entry<Product, Double> entry : cart.entrySet()) {
            Product product = entry.getKey();
            double quantity = entry.getValue();
            double cost = product.getPrice() * quantity;

            // Format the information for this product
            String detail = "Προιόν: " + product.getTitle() + ", Ποσότητα: " + quantity + ", Κόστος: " + cost + " €";
            details.add(detail);
        }
        return details;
    }
    public void checkout() {
        if (cart.isEmpty()) {
            System.out.println("Το καλάθι είναι άδειο.");
            return;
        }

        // Μείωση αποθέματος προϊόντων
        for (Map.Entry<Product, Double> entry : cart.entrySet()) {
            Product product = entry.getKey();
            double quantity = entry.getValue();
            product.reduceQuantity(quantity);
        }

        // Ενημέρωση ημερομηνίας παραγγελίας
        orderDate = LocalDateTime.now();
        System.out.println("Η παραγγελία ολοκληρώθηκε. Ημερομηνία: " + orderDate);

        // Εκκαθάριση καλαθιού μετά την παραγγελία
        cart.clear();
    }
    public void saveOrderToFile(String username) {
        String fileName = "order_history_" + username + ".txt";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            // Γράφουμε την ημερομηνία και ώρα παραγγελίας
            writer.write("Ημερομηνία Παραγγελίας: " + (getOrderDate() != null ? getOrderDate() : "Άγνωστη") + "\n");

            // Γράφουμε τα προϊόντα της παραγγελίας
            for (Map.Entry<Product, Double> entry : cart.entrySet()) {
                writer.write("Προϊόν: " + entry.getKey().getTitle() +
                        ", Ποσότητα: " + entry.getValue() +
                        ", Κόστος: " + (entry.getKey().getPrice() * entry.getValue()) + " €\n");
            }

            // Γράφουμε το συνολικό κόστος
            writer.write("Συνολικό Κόστος: " + calculateTotalCost() + " €\n");
            writer.write("-------------------------------\n");
        } catch (IOException e) {
            System.err.println("Σφάλμα κατά την αποθήκευση του ιστορικού παραγγελιών: " + e.getMessage());
        }
    }

}