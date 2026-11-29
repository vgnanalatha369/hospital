package shop;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;

public class ProductDAO {

    ArrayList<Product> productList = new ArrayList<>();

    HashMap<Integer, Double> priceMap = new HashMap<>();

    // 1. Retrieve products from MySQL
    public void loadProducts() {

        String query = "SELECT * FROM products";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {

                int id = rs.getInt("product_id");
                String name = rs.getString("product_name");
                double price = rs.getDouble("price");
                int stock = rs.getInt("stock_quantity");

                Product p = new Product(id, name, price, stock);

                // Store product object in ArrayList
                productList.add(p);

                // Store product ID and price in HashMap
                priceMap.put(id, price);
            }

            System.out.println("Products retrieved successfully");

        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 2. Display all products using ArrayList
    public void displayProducts() {

        for (Product p : productList) {
            p.display();
        }
    }

    // 3. Search product price using HashMap
    public void searchPrice(int id) {

        if (priceMap.containsKey(id)) {

            System.out.println(
                "Product Price: ₹" + priceMap.get(id)
            );
        }
        else {
            System.out.println("Product ID not found");
        }
    }

    // 4. Display products costing more than 5000
    public void displayExpensiveProducts() {

        System.out.println("Products costing more than ₹5000:");

        for (Product p : productList) {

            if (p.getPrice() > 5000) {
                p.display();
            }
        }
    }

    // 5. Update price in database and collections
    public void updatePrice(int id, double newPrice) {

        String query =
            "UPDATE products SET price = ? WHERE product_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, newPrice);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                // Update ArrayList object
                for (Product p : productList) {

                    if (p.getProductId() == id) {

                        p.setPrice(newPrice);
                        break;
                    }
                }

                // Update HashMap entry
                priceMap.put(id, newPrice);

                System.out.println("Product price updated successfully");
            }
            else {
                System.out.println("Product ID not found in database");
            }

        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
