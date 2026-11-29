package shopping;
import java.sql.*;

public class OrderDAO {

    private Connection con;

    public OrderDAO() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/shopping_db",
                "root",
                "Admin@123"
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Insert Customer
    public void insertCustomer(Customer c) {

        String sql = "INSERT INTO customers VALUES (?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, c.getCustomerId());
            ps.setString(2, c.getCustomerName());
            ps.setString(3, c.getEmail());

            ps.executeUpdate();

            System.out.println("Customer inserted successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Insert Product
    public void insertProduct(Product p) {

        String sql = "INSERT INTO products VALUES (?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, p.getProductId());
            ps.setString(2, p.getProductName());
            ps.setDouble(3, p.getPrice());

            ps.executeUpdate();

            System.out.println("Product inserted successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Insert Order
    public void insertOrder(Order o) {

        String sql = "INSERT INTO orders VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, o.getOrderId());
            ps.setInt(2, o.getCustomer().getCustomerId());
            ps.setInt(3, o.getProduct().getProductId());
            ps.setInt(4, o.getQuantity());
            ps.setDouble(5, o.getTotalAmount());

            ps.executeUpdate();

            System.out.println("Order inserted successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Display Orders using JOIN
    public void displayOrders() {

        String sql =
            "SELECT c.customer_name, p.product_name, " +
            "o.quantity, o.total_amount " +
            "FROM orders o " +
            "INNER JOIN customers c ON o.customer_id = c.customer_id " +
            "INNER JOIN products p ON o.product_id = p.product_id";

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n------ ORDER DETAILS ------");

            while (rs.next()) {

                System.out.println("Customer Name: " +
                    rs.getString("customer_name"));

                System.out.println("Product Name: " +
                    rs.getString("product_name"));

                System.out.println("Quantity: " +
                    rs.getInt("quantity"));

                System.out.println("Total Amount: " +
                    rs.getDouble("total_amount"));

                System.out.println("--------------------------");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Close Connection
    public void closeConnection() {
        try {
            if (con != null) {
                con.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
