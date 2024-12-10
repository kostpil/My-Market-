package api;
//κλάση πελάτη, υποκλάση του api.User

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Customer extends User {
   private ShoppingCart cart;
   private OrderHistory orderHistory;
   private Map<String, List<Product>> productCatalog;




   public Customer(String username,String password,String role) {
      super(username,password,role);
      this.cart=new ShoppingCart();
      this.orderHistory = new OrderHistory();
   }


   public  List<Product> SearchProduct(String title) {
      List<Product> matchingProducts = new ArrayList<>();
      for (List<Product> products : productCatalog.values()) {
         for (Product product : products) {
            if (product.getTitle().toLowerCase().contains(title.toLowerCase())) {
               matchingProducts.add(product);
            }
         }
      }
      return matchingProducts;
   }

   public void addToCart(Product product, double quantity) {
      cart.addProduct(product, quantity);
   }



   public void updateCart(Product product, double quantity) {
      cart.updateProductQuantity(product, quantity); //!!!mporei na exei thema
   }
   public void removeFromCart(Product product) {
      cart.deleteProduct(product);
   }

   public void checkout() {
      cart.checkout();
      orderHistory.addOrder(cart); // Save the cart to order history
      this.cart = new ShoppingCart(); // Create a new cart after checkout
   }


   public ShoppingCart getCart() {
      return cart;
   }
   public void viewOrderHistory() {
      orderHistory.viewOrders();
   }
}














