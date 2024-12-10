package api;

import java.time.LocalDateTime; // Χρησιμοποιούμε αυτή τη βιβλιοθήκη για να μπορεί ο πελάτης να δει την
                                // ημερομηνία παραγγελίας απο το OrderHistory
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ShoppingCart
{
    private Map<Product, Double> cart;
    private LocalDateTime orderDate;

    public Map<Product, Double> getCart() {
        return cart;
    }

    public void addProduct(Product product, double quantity) { //to xreiazomaste gia tis ipoloipes klaseis
        if (quantity <= 0) {
            System.out.println("Invalid quantity.");
            return;

        }//enimeronei tin posotita tou prointos
        cart.put(product, cart.getOrDefault(product, 0.0) + quantity);
        System.out.println("Added " + quantity + " units of " + product.getTitle() + " to the cart.");
        calculateTotalCost();

    }
    public ShoppingCart()
    {
        cart = new HashMap<>();
    }

    void deleteProduct(Product product){
        cart.remove(product);
    }
//ΞΑΝΑΔΕΣ
    public void updateProductQuantity(Product product, double quantity) {
        if (cart.containsKey(product)) {
            // Ελέγχει την διαθεσιμότητα του προϊόντος στην καθορισμένη ποσότητα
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
    }
   public double calculateTotalCost(){
        double sum = 0.0;
        for(Map.Entry<Product, Double> entry : cart.entrySet()){
            sum += entry.getKey().getPrice()*entry.getValue();
        }
        return sum;
    }

   public List<String> Information()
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
            System.out.println("The cart is empty, cannot checkout.");
            return;
        }}
}