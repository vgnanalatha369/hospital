package order;

import java.sql.*;
import java.util.LinkedHashMap;

public class OrderDAO {

    // Retrieve all orders
    public LinkedHashMap<Integer, Order> getAllOrders()
            throws SQLException {

        LinkedHashMap<Integer, Order> orders = new LinkedHashMap<>();

        String sql = "SELECT * FROM orders ORDER BY order_id";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Order order = new Order(
                    rs.getInt("order_id"),
                    rs.getString("customer_name"),
                    rs.getString("product_name"),
                    rs.getDouble("total_amount"),
                    rs.getString("order_status")
                );

                orders.put(order.getOrderId(), order);
            }
        }

        return orders;
    }

    // Insert a new order
    public void insertOrder(Order order) throws SQLException {

        String sql = "INSERT INTO orders VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, order.orderId);
            ps.setString(2, order.customerName);
            ps.setString(3, order.productName);
            ps.setDouble(4, order.totalAmount);
            ps.setString(5, order.orderStatus);

            ps.executeUpdate();

            System.out.println("Order inserted successfully.");
        }
    }

    // Update order status
    public void updateOrderStatus(int orderId, String status)
            throws SQLException {

        String sql = "UPDATE orders SET order_status = ? WHERE order_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, orderId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Order status updated successfully.");
            } else {
                System.out.println("Order not found.");
            }
        }
    }

    // Delete an order
    public void deleteOrder(int orderId) throws SQLException {

        String sql = "DELETE FROM orders WHERE order_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, orderId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Order deleted successfully.");
            } else {
                System.out.println("Order not found.");
            }
        }
    }
}
