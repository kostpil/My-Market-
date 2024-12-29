package api;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Η κλάση ShoppingCart διαχειρίζεται το καλάθι αγορών ενός χρήστη.
 * Περιλαμβάνει λειτουργίες για την προσθήκη, ενημέρωση και διαγραφή προϊόντων,
 * καθώς και για την ολοκλήρωση παραγγελιών.
 */
public class ShoppingCart {
    private final Map<Product, Double> cart;
    private LocalDateTime orderDate;

    /**
     * Δημιουργεί ένα νέο, άδειο καλάθι αγορών.
     */
    public ShoppingCart() {
        cart = new HashMap<>();
    }

    /**
     * Επιστρέφει τα προϊόντα που υπάρχουν στο καλάθι.
     * @return Ένας χάρτης (Map) με τα προϊόντα και τις ποσότητες τους.
     */
    public Map<Product, Double> getCart() {
        return cart;
    }

    /**
     * Αδειάζει το καλάθι αγορών.
     */
    public void clear() {
        cart.clear();
    }

    /**
     * Προσθέτει ένα προϊόν στο καλάθι.
     * @param product Το προϊόν που θα προστεθεί.
     * @param quantity Η ποσότητα του προϊόντος.
     */
    public void addProduct(Product product, double quantity) {
        if (quantity <= 0) {
            System.out.println("Μη διαθέσιμη ποσότητα.");
            return;
        }
        cart.put(product, cart.getOrDefault(product, 0.0) + quantity);
        System.out.println("Προστέθηκαν " + quantity + " τεμάχια/κιλά " + product.getTitle() + " στο καλάθι.");
        calculateTotalCost();
    }

    /**
     * Διαγράφει ένα προϊόν από το καλάθι.
     * @param product Το προϊόν που θα διαγραφεί.
     */
    public void deleteProduct(Product product) {
        cart.remove(product);
    }

    /**
     * Ενημερώνει την ποσότητα ενός προϊόντος στο καλάθι.
     * @param product Το προϊόν που θα ενημερωθεί.
     * @param quantity Η νέα ποσότητα.
     * @throws IllegalArgumentException Αν το προϊόν δε βρεθεί στο καλάθι.
     */
    public void updateProductQuantity(Product product, double quantity) {
        if (cart.containsKey(product)) {
            double currentQuantity = cart.get(product);
            double difference = quantity - currentQuantity;
            product.reduceQuantity(difference);
            cart.put(product, quantity);
        } else {
            throw new IllegalArgumentException("Δεν βρέθηκε το προϊόν.");
        }
    }

    /**
     * Επιστρέφει την ημερομηνία της παραγγελίας.
     * @return Η ημερομηνία της παραγγελίας.
     */
    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    /**
     * Υπολογίζει το συνολικό κόστος όλων των προϊόντων στο καλάθι.
     * @return Το συνολικό κόστος.
     */
    public double calculateTotalCost() {
        double totalCost = 0;
        for (Map.Entry<Product, Double> entry : cart.entrySet()) {
            Product product = entry.getKey();
            double quantity = entry.getValue();
            totalCost += product.getPrice() * quantity;
        }
        return totalCost;
    }

    /**
     * Ολοκληρώνει την παραγγελία, μειώνει τα αποθέματα των προϊόντων και αδειάζει το καλάθι.
     */
    public void checkout() {
        if (cart.isEmpty()) {
            System.out.println("Το καλάθι είναι άδειο.");
            return;
        }

        for (Map.Entry<Product, Double> entry : cart.entrySet()) {
            Product product = entry.getKey();
            double quantity = entry.getValue();
            product.reduceQuantity(quantity);
        }

        orderDate = LocalDateTime.now();
        System.out.println("Η παραγγελία ολοκληρώθηκε. Ημερομηνία: " + orderDate);
        cart.clear();
    }

    /**
     * Αποθηκεύει την παραγγελία σε αρχείο με βάση το όνομα χρήστη.
     * @param username Το όνομα χρήστη.
     */
    public void saveOrderToFile(String username) {
        String fileName = "order_history_" + username + ".txt";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            writer.write("Ημερομηνία Παραγγελίας: " + (getOrderDate() != null ? getOrderDate() : "Άγνωστη") + "\n");

            for (Map.Entry<Product, Double> entry : cart.entrySet()) {
                writer.write("Προϊόν: " + entry.getKey().getTitle() +
                        ", Ποσότητα: " + entry.getValue() +
                        ", Κόστος: " + (entry.getKey().getPrice() * entry.getValue()) + " €\n");
            }

            writer.write("Συνολικό Κόστος: " + calculateTotalCost() + " €\n");
            writer.write("-------------------------------\n");
        } catch (IOException e) {
            System.err.println("Σφάλμα κατά την αποθήκευση του ιστορικού παραγγελιών: " + e.getMessage());
        }
    }

    /**
     * Επιστρέφει τις λεπτομέρειες του καλαθιού ως λίστα.
     * @return Μια λίστα με τις λεπτομέρειες των προϊόντων στο καλάθι.
     */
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
}