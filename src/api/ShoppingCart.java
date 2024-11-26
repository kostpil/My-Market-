package api;
import java.util.HashMap;
import java.util.Map;
import api.Product;

public class ShoppingCart
{
    private Map<Product, Double> cart;

    //Κατασκευαστής που δημιουργεί καινούργιο καλάθι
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
            //} else {
            //    throw new IllegalArgumentException("Insufficient product quantity available.");
            //}
        } else {
            throw new IllegalArgumentException("Δεν βρέθηκε το προιόν");
        }
    }

    double calculateTotalPrice(){
        double sum = 0.0;
        for(double p: cart.values()){
            sum += p.getPrice();
        }
        return sum;
    }

}