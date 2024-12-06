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

   public ShoppingCart getCart() {
      return cart;
   }
   public void viewOrderHistory() {
      orderHistory.viewOrders();
   }
   public void SearchProduct(String title) {
   }

   public void AddProduct() {

   }



   public void DeleteProduct(String title)
   {

   }

   public void EndOrder() {

   }

   public void WatchOrderHistory() {

   }

}














