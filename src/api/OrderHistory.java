package api;

import java.util.ArrayList;
import java.util.List;

public class OrderHistory {

    private List<ShoppingCart> orders;

    public OrderHistory()
    {
        orders=new ArrayList<>();
    }

    public void addOrder(ShoppingCart cart)
    {

        orders.add(cart);
    }

    public void viewOrders() {
        if (orders.isEmpty()) {
            System.out.println("No orders found.");
        } else {
            for (int i = 0; i < orders.size(); i++) {
                ShoppingCart cart = orders.get(i);
                System.out.println("Order #" + (i + 1) + ":");
                System.out.println(cart.toString());

            }
        }
    }
    public List<ShoppingCart> getOrders() {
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
            sb.append(cart.toString()).append("\n");
        }
        return sb.toString();
    }

}