public class Product
{
    private String title, discription, category, subCategory;
    private double price, quantity;

    //ΚΑΤΑΣΚΕΥΑΣΤΗΣ

    public Product(String title, String discription, String category, String subCategory, double price, double quantity){
        this.title = title;
        this.discription = discription;
        this.category = category;
        this.subCategory = subCategory;
        this.price = price;
        this.quantity = quantity;
    }


    //SETTERS και GETTERS

    void setTitle(String title){
        this.title = title;
    }
    void setDiscription(String discription){
        this.discription = discription;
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
    void setQuantity(double quantity){
        this.quantity = quantity;
    }
    String getTitle(){
        return title;
    }
    String getDiscription(){
        return discription;
    }
    String getCategory(){
        return category;
    }
    String getSubCategory(){
        return subCategory;
    }
    double getPrice(){
        return price;
    }
    double getQuantity(){
        return quantity;
    }

}




