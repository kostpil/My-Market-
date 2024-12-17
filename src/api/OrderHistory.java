package api;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class OrderHistory {
    private static List<ShoppingCart> orders;

    public OrderHistory() //Κατασκευστης για ιστορικο παραγγελιων
    {
        orders = new ArrayList<>();
    }

    public void addOrder(ShoppingCart cart) {
        orders.add(cart); // Προσθήκη του καλαθιού στο ιστορικό παραγγελιών
        System.out.println("Η παραγγελία προστέθηκε στο ιστορικό.");
    }

    // Εμφάνιση ιστορικού παραγγελιών
    public String viewOrders() {
        if (orders.isEmpty()) {
            return "Δεν υπάρχουν παραγγελίες.";
        } else {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < orders.size(); i++) {
                ShoppingCart cart = orders.get(i);
                sb.append("Παραγγελία #").append(i + 1).append("\n");
                sb.append("Ημερομηνία: ").append(cart.getOrderDate()).append("\n");
                for (Map.Entry<Product, Double> entry : cart.getCart().entrySet()) {
                    sb.append(entry.getKey().getTitle()).append(" - Ποσότητα: ").append(entry.getValue())
                            .append(" - Κόστος: ").append(entry.getKey().getPrice() * entry.getValue()).append("€\n");
                }
                sb.append("Συνολικό Κόστος: ").append(cart.calculateTotalCost()).append("€\n\n");
            }
            return sb.toString();
        }
    }

    public static List<ShoppingCart> getOrders() {
        return orders;
    }

    public String toString() {
        if (orders.isEmpty()) {
            return "Δεν υπάρχουν παραγγελίες στο ιστορικό.";
        }

        StringBuilder sb = new StringBuilder("Ιστορικό Παραγγελιών:\n");
        for (int i = 0; i < orders.size(); i++) {
            ShoppingCart cart = orders.get(i);
            sb.append("Παραγγελία #").append(i + 1).append(":\n");
            sb.append("Ημερομηνία Παραγγελίας: ").append(cart.getOrderDate() != null ? cart.getOrderDate() : "Άγνωστη").append("\n");
            sb.append(cart).append("\n");
        }
        return sb.toString();
    }

}