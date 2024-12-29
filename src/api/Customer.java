package api;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Η κλάση Customer κληρονομεί την κλάση User και παρέχει λειτουργίες για τη διαχείριση
 * καλαθιού αγορών, ιστορικού παραγγελιών, καθώς και αναζήτησης προϊόντων.
 */
public class Customer extends User {

   private ShoppingCart cart;
   public OrderHistory orderHistory; // Το ιστορικό παραγγελιών (δημόσιο για ευκολία πρόσβασης, μπορεί να αναθεωρηθεί)
   public Map<String, List<Product>> productCatalog; // Ο κατάλογος προϊόντων (δημόσιος, μπορεί να αναθεωρηθεί)

   /**
    * Κατασκευαστής για την κλάση Customer.
    * Αρχικοποιεί το καλάθι αγορών και το ιστορικό παραγγελιών για τον πελάτη.
    *
    * @param username το όνομα χρήστη του πελάτη
    * @param password ο κωδικός πρόσβασης του πελάτη
    * @param role     ο ρόλος του χρήστη (π.χ., "customer")
    */
   public Customer(String username, String password, String role) {
      super(username, password, role);
      this.cart = new ShoppingCart();
      this.orderHistory = new OrderHistory();
   }

   /**
    * Αναζητεί προϊόντα με βάση τον τίτλο και/ή την κατηγορία.
    *
    * @param title    ο τίτλος του προϊόντος για αναζήτηση (προαιρετικό)
    * @param category η κατηγορία του προϊόντος για αναζήτηση (προαιρετικό)
    * @return μια λίστα προϊόντων που ταιριάζουν στα κριτήρια αναζήτησης
    */
   public List<Product> searchProducts(String title, String category) {
      List<Product> result = new ArrayList<>();

      // Αναζήτηση με τίτλο και κατηγορία
      if (title != null && !title.isEmpty() && category != null && !category.isEmpty()) {
         for (String cat : productCatalog.keySet()) {
            if (cat.equalsIgnoreCase(category)) {
               for (Product product : productCatalog.get(cat)) {
                  if (product.getTitle().toLowerCase().contains(title.toLowerCase())) {
                     result.add(product);
                  }
               }
            }
         }
      }
      // Αναζήτηση μόνο με τίτλο
      else if (title != null && !title.isEmpty()) {
         for (List<Product> products : productCatalog.values()) {
            for (Product product : products) {
               if (product.getTitle().toLowerCase().contains(title.toLowerCase())) {
                  result.add(product);
               }
            }
         }
      }
      // Αναζήτηση μόνο με κατηγορία
      else if (category != null && !category.isEmpty()) {
         for (String cat : productCatalog.keySet()) {
            if (cat.equalsIgnoreCase(category)) {
               result.addAll(productCatalog.get(cat));
            }
         }
      }

      return result;
   }

   /**
    * Προσθέτει το προϊόν και την ποσότητα που δίνεται στο καλάθι του πελάτη.
    *
    * @param product  το προϊόν που θα προστεθεί
    * @param quantity η ποσότητα του προϊόντος
    */
   public void addToCart(Product product, double quantity) {
      cart.addProduct(product, quantity);
   }

   /**
    * Ενημερώνει την ποσότητα ενός προϊόντος στο καλάθι του πελάτη.
    *
    * @param product  το προϊόν που θα ενημερωθεί
    * @param quantity η νέα ποσότητα του προϊόντος
    */
   public void updateCart(Product product, double quantity) {
      cart.updateProductQuantity(product, quantity);
   }

   /**
    * Αφαιρεί το προϊόν που δίνεται ως όρισμα από το καλάθι του πελάτη.
    *
    * @param product το προϊόν που θα αφαιρεθεί
    */
   public void removeFromCart(Product product) {
      cart.deleteProduct(product);
   }

   /**
    * Πραγματοποιεί την πληρωμή (checkout) του καλαθιού.
    * Προσθέτει την παραγγελία στο ιστορικό παραγγελιών και δημιουργεί νέο άδειο καλάθι.
    */
   public void checkout() {
      orderHistory.addOrder(cart); // Προσθήκη της παραγγελίας στο ιστορικό
      this.cart = new ShoppingCart(); // Δημιουργία νέου άδειου καλαθιού
   }

   /**
    * Επιστρέφει το καλάθι αγορών του πελάτη.
    *
    * @return το καλάθι αγορών
    */
   public ShoppingCart getCart() {
      return cart;
   }

   /**
    * Εμφανίζει το ιστορικό παραγγελιών του πελάτη.
    */
   public void viewOrderHistory() {
      orderHistory.viewOrders();
   }
}