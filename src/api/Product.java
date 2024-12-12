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

    void setTitle(String title){this.title = title; }
    void setDescription(String description){
        this.description = description;
    }
    void setCategory(String category){
        this.category = category;
    }
    void setSubcategory(String subcategory){
        this.subcategory = subcategory;
    }
    void setPrice(double price){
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
    public boolean isAvailable(double requestedQuantity) {
        return requestedQuantity > 0 && requestedQuantity <= this.quantity;
    }

    public void reduceQuantity(double amount)
    {
        this.quantity -= amount;
    }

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




