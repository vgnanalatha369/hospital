package customer;

import java.sql.*;
import java.util.TreeMap;

public class CustomerDAO {

    TreeMap<Integer, Customer> customers = new TreeMap<>();

    // 1. Retrieve customers from database
    public void loadCustomers() {

        String query = "SELECT * FROM customers";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {

                int id = rs.getInt("customer_id");
                String name = rs.getString("customer_name");
                String phone = rs.getString("phone_number");
                String city = rs.getString("city");

                Customer c = new Customer(id, name, phone, city);

                customers.put(id, c);
            }

            System.out.println("Customers retrieved successfully");

        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 2. Display customers using entrySet()
    public void displayCustomers() {

        for (var entry : customers.entrySet()) {

            System.out.println("Customer ID: " + entry.getKey());

            entry.getValue().display();
        }
    }

    // 3. Search customer using customer ID
    public void searchCustomer(int id) {

        Customer c = customers.get(id);

        if (c != null) {
            System.out.println("Customer Found:");
            c.display();
        }
        else {
            System.out.println("Customer not found");
        }
    }

    // 4. Display first customer using firstKey()
    public void displayFirstCustomer() {

        if (!customers.isEmpty()) {

            int id = customers.firstKey();

            System.out.println("First Customer:");
            customers.get(id).display();
        }
    }

    // 5. Display last customer using lastKey()
    public void displayLastCustomer() {

        if (!customers.isEmpty()) {

            int id = customers.lastKey();

            System.out.println("Last Customer:");
            customers.get(id).display();
        }
    }

    // 6. Update phone number in database and TreeMap
    public void updatePhoneNumber(int id, String newPhone) {

        String query =
            "UPDATE customers SET phone_number = ? WHERE customer_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, newPhone);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                Customer c = customers.get(id);

                if (c != null) {
                    c.setPhoneNumber(newPhone);
                }

                System.out.println("Phone number updated successfully");
            }
            else {
                System.out.println("Customer ID not found in database");
            }

        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 7. Display total number of customers
    public void displayCount() {

        System.out.println(
            "Total Customers: " + customers.size()
        );
    }
}
