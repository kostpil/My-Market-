package api;
import java.util.Objects;

public class Product
{
    private String title, description, category, subCategory;
    private double price;
    private double quantity;

    //ΚΑΤΑΣΚΕΥΑΣΤΗΣ

    public Product(String title, String description, String category, String subCategory, double price, double quantity){
        this.title = title;
        this.description = description;
        this.category = category;
        this.subCategory = subCategory;
        this.price = price;
        this.quantity = quantity;
    }


    //SETTERS και GETTERS

    void setTitle(String title){
        this.title = title;
    }
    void setDescription(String description){
        this.description = description;
    }
    void setCategory(String category){
        this.category = category;
    }
    void setSubCategory(String subCategory){
        this.subCategory = subCategory;
    }
    void setPrice(double price){
        this.price = price;
    }
    private void setQuantity(double quantity){
        this.quantity = quantity;
    }
    String getTitle(){
        return title;
    }
    String getDescription(){
        return description;
    }
    String getCategory(){
        return category;
    }
    String getSubCategory(){
        return subCategory;
    }
    public double getPrice(){
        return price;
    }
    private double getQuantity(){
        return quantity;
    }
    public boolean isAvailable(double requestedQuantity) {
        return requestedQuantity > 0 && requestedQuantity <= this.quantity;
    }

    public void reduceQuantity(double amount)
    {
        this.quantity -= amount;
    }
}




