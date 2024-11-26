
//κλάση για τον πελάτη του μαγαζιού

import java.util.ArrayList;
import java.util.List;

public class Customer extends User{
   private ShoppingCart cart;
   private List<OrderHistory> orderhistory;



   public Customer(String username,String password,String role) {
      super(username,password,role);
      this.cart=new ShoppingCart();
      this.orderhistory = new ArrayList<>();
   }

   public ShoppingCart getCart()
   {
      return cart;
   }

   public List<OrderHistory> getOrderhistory()
   {
      return orderhistory;
   }

   public void SearchProduct(String title) {

   }

   public void AddProduct() {

   }

   public void ChangeQuantity(int ammount) {

   }

   public void DeleteProduct(String title)
   {

   }

   public void EndOrder() {

   }

   public void WatchOrderHistory() {

   }

}














