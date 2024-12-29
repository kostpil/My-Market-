package api;

/**
 * Η κλάση Product αντιπροσωπεύει ένα προϊόν με τις ιδιότητές του, όπως τίτλο,
 * περιγραφή, κατηγορία, υποκατηγορία, τιμή και ποσότητα.
 */
public class Product {
    private String title, description, category, subcategory;
    private double price;
    private double quantity;

    /**
     * Κατασκευαστής για την κλάση Product.
     *
     * @param title       ο τίτλος του προϊόντος
     * @param description η περιγραφή του προϊόντος
     * @param category    η κατηγορία του προϊόντος
     * @param subcategory η υποκατηγορία του προϊόντος
     * @param price       η τιμή του προϊόντος
     * @param quantity    η διαθέσιμη ποσότητα του προϊόντος
     */
    public Product(String title, String description, String category, String subcategory, double price, double quantity) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.subcategory = subcategory;
        this.price = price;
        this.quantity = quantity;
    }

    // SETTERS
    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setSubcategory(String subcategory) {
        this.subcategory = subcategory;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    // GETTERS
    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public String getSubcategory() {
        return subcategory;
    }

    public double getPrice() {
        return price;
    }

    public double getQuantity() {
        return quantity;
    }

    /**
     * Ελέγχει αν το προϊόν έχει διαθέσιμη την επιθυμητή ποσότητα.
     *
     * @param requestedQuantity η ζητούμενη ποσότητα
     * @return true αν υπάρχει επαρκής ποσότητα, αλλιώς false
     */
    public boolean isAvailable(double requestedQuantity) {
        return requestedQuantity > 0 && requestedQuantity <= this.quantity;
    }

    /**
     * Μειώνει την ποσότητα του προϊόντος.
     *
     * @param amount το ποσό που θα αφαιρεθεί από την ποσότητα
     */
    public void reduceQuantity(double amount) {
        this.quantity -= amount;
    }

    /**
     * Ελέγχει αν το προϊόν μετριέται σε κιλά.
     *
     * @return true αν μετριέται σε κιλά ή αν ανήκει στην κατηγορία "Φρέσκα τρόφιμα"
     */
    public boolean isMeasuredInKg() {
        return String.valueOf(this.quantity).toLowerCase().contains("kg") || category.equalsIgnoreCase("Φρέσκα τρόφιμα");
    }

    /**
     * Επιστρέφει μια συμβολοσειρά με τις λεπτομέρειες του προϊόντος.
     *
     * @return μια συμβολοσειρά που περιγράφει το προϊόν
     */
    @Override
    public String toString() {
        return "Προϊόν{" +
                "τίτλος='" + title + '\'' +
                ", περιγραφή='" + description + '\'' +
                ", κατηγορία='" + category + '\'' +
                ", υποκατηγορία='" + subcategory + '\'' +
                ", τιμή=" + price +
                ", ποσότητα=" + quantity +
                '}';
    }
}