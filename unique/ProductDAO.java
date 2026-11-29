package unique;

import java.sql.*;
import java.util.HashSet;

public class ProductDAO {

    HashSet<String> categories = new HashSet<>();

    // 1. Retrieve categories from MySQL
    public void loadCategories() {

        String query = "SELECT * FROM products";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {

                String category = rs.getString("category");

                // Add category to HashSet
                categories.add(category);
            }

            System.out.println("Categories retrieved successfully");

        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 2. Display all unique categories
    public void displayCategories() {

        System.out.println("Unique Product Categories:");

        for (String category : categories) {
            System.out.println(category);
        }
    }

    // 3. Search category using contains()
    public void searchCategory(String category) {

        if (categories.contains(category)) {
            System.out.println(category + " category exists");
        }
        else {
            System.out.println(category + " category does not exist");
        }
    }

    // 4. Add a new category
    public void addCategory(String category) {

        if (categories.add(category)) {
            System.out.println(category + " category added successfully");
        }
        else {
            System.out.println(category + " category already exists");
        }
    }

    // 5. Remove a category
    public void removeCategory(String category) {

        if (categories.remove(category)) {
            System.out.println(category + " category removed successfully");
        }
        else {
            System.out.println(category + " category not found");
        }
    }

    // 6. Display total unique categories
    public void displayCount() {

        System.out.println("Total Unique Categories: " + categories.size());
    }
}