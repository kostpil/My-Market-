//ΕΤΟΙΜΟ ΑΠΟ ΣΧΟΛΙΑ
package api;
import java.util.Objects;

public class Product
{
    private String title, description, category, subcategory;
    private double price;
    private double quantity;

    //ΚΑΤΑΣΚΕΥΑΣΤΗΣ

    public Product(String title, String description, String category, String subcategory, double price, double quantity){
        this.title = title;
        this.description = description;
        this.category = category;
        this.subcategory = subcategory;
        this.price = price;
        this.quantity = quantity;
    }


    //SETTERS και GETTERS

    public void setTitle(String title){this.title = title; }
    public void setDescription(String description){
        this.description = description;
    }
    public void setCategory(String category){
        this.category = category;
    }
    public void setSubcategory(String subcategory){
        this.subcategory = subcategory;
    }
    public void setPrice(double price){
        this.price = price;
    }
    public void setQuantity(double quantity){
        this.quantity = quantity;
    }
    public String getTitle(){
        return title;
    }
    public String getDescription(){
        return description;
    }
    public String getCategory(){
        return category;
    }
    public String getSubcategory(){
        return subcategory;
    }
    public double getPrice(){
        return price;
    }
    public double getQuantity(){
        return quantity;
    }

    //επιστρέφει αν ένα προιόν έχει διαθέσιμη την επιθυμητή προσότητα
    public boolean isAvailable(double requestedQuantity) {
        return requestedQuantity > 0 && requestedQuantity <= this.quantity;
    }

    //μειώνει την ποσότητα του προιόντος
    public void reduceQuantity(double amount)
    {
        this.quantity -= amount;
    }
    public boolean isMeasuredInKg() {
        return String.valueOf(this.quantity).toLowerCase().contains("kg") || category.equalsIgnoreCase("Φρέσκα τρόφιμα");
    }

    // Επιστρέφει αν η ποσότητα είναι σε τεμάχια
    public boolean isMeasuredInPieces() {
        return !isMeasuredInKg();}// Αν δεν είναι σε κιλά, θεωρούμε ότι είναι σε τεμάχια

    public String toString() {
        return "Product{" +
                "title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", category='" + category + '\'' +
                ", subcategory='" + subcategory + '\'' +
                ", price=" + price +
                ", quantity=" + quantity +
                '}';
    }
}




