//ΕΤΟΙΜΟ ΑΠΟ ΣΧΟΛΙΑ ΛΟΓΙΚΑ
package api;


import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Customer extends User { //Κληρονομει την κλαση User
   private ShoppingCart cart;
   public OrderHistory orderHistory;  // ξαναδες για το public
   public Map<String, List<Product>> productCatalog; // ξαναδες για το public




   public Customer(String username,String password,String role) { //κατασκευαστης για την κλαση customer
      super(username,password,role);
      this.cart=new ShoppingCart();
      this.orderHistory = new OrderHistory();
   }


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

   public Map<String, List<Product>> getProductCatalog() {
      return productCatalog;
   }


   public void addToCart(Product product, double quantity) { //προσθέτει το προιον και την ποσοτητα που δινεται στο καλάθι
      cart.addProduct(product, quantity);
   }



   public void updateCart(Product product, double quantity) { //ενημερώνει το καλαθι
      cart.updateProductQuantity(product, quantity); //!!!mporei na exei thema
   }
   public void removeFromCart(Product product) //αφαιρεί το προϊον που υπαρχει ως ορισμα απο το καλαθι
   {
      cart.deleteProduct(product);
   }

   public void checkout() {
      // Ολοκληρώνουμε την παραγγελία στο καλάθι
      cart.checkout();

      // Προσθήκη της παραγγελίας στο ιστορικό
      orderHistory.addOrder(cart);

      // Δημιουργούμε ένα καινούριο καλάθι για την επόμενη παραγγελία
      this.cart = new ShoppingCart();
      System.out.println("Η παραγγελία ολοκληρώθηκε και αποθηκεύτηκε στο ιστορικό.");
   }

   public ShoppingCart getCart() //επιστρέφει το καλάθι της παραγγελίας
   {
      return cart;
   }

   public void viewOrderHistory() {
      // Εμφάνιση του ιστορικού παραγγελιών
      orderHistory.viewOrders();
   }}














