//ΕΤΟΙΜΟ ΑΠΟ ΣΧΟΛΙΑ
package api;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class OrderHistory {
    private static List<ShoppingCart> orders;
    public OrderHistory() //Κατασκευστης για ιστορικο παραγγελιων
    {
        orders=new ArrayList<>();
    }

    public void addOrder(ShoppingCart cart) {
        orders.add(cart); // Προσθήκη του καλαθιού στο ιστορικό παραγγελιών
        System.out.println("Η παραγγελία προστέθηκε στο ιστορικό.");
    }

    public void viewOrders() {
        if (orders.isEmpty()) {
            System.out.println("Δεν υπάρχουν παραγγελίες στο ιστορικό.");
        } else {
            for (int i = 0; i < orders.size(); i++) {
                ShoppingCart cart = orders.get(i);
                System.out.println("Παραγγελία #" + (i + 1) + ":");
                System.out.println("Ημερομηνία: " + cart.getOrderDate());
                for (Map.Entry<Product, Double> entry : cart.getCart().entrySet()) {
                    Product product = entry.getKey();
                    double quantity = entry.getValue();
                    System.out.println("Προϊόν: " + product.getTitle() + ", Ποσότητα: " + quantity + ", Κόστος: " + (product.getPrice() * quantity) + "€");
                }
            }
        }
    }
    public static List<ShoppingCart> getOrders() {
        return orders;
    }
    public String toString() {
        if (orders.isEmpty()) {
            return "No orders in history.";
        }

        StringBuilder sb = new StringBuilder("Order History:\n");
        for (int i = 0; i < orders.size(); i++) {
            ShoppingCart cart = orders.get(i);

            sb.append("Order #").append(i + 1).append(":\n");
            sb.append("Order Date: ").append(cart.getOrderDate() != null ? cart.getOrderDate() : "Unknown").append("\n");
            sb.append(cart).append("\n");
        }
        return sb.toString();
    }

}