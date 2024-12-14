package api;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class CategoryLoader {
    private static Map<String, String[]> categories;

    static {
        categories = new HashMap<>();
        loadCategories("categories_subcategories.txt");
    }

    public static void loadCategories(String filePath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(" ");
                String category = parts[0].trim();
                String[] subcategories = parts[1].split("@");
                categories.put(category, subcategories);
            }
        } catch (IOException e) {
            System.out.println("Σφάλμα κατά την φόρτωση των κατηγοριών: " + e.getMessage());
        }
    }

    public static Map<String, String[]> getCategories() {
        return categories;
    }
}