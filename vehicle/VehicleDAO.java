package vehicle;

import java.sql.*;

public class VehicleDAO {

    private Connection con;

    public VehicleDAO() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/rental_db",
                "root",
                "Admin@123"
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 1. Insert Vehicle
    public void insertVehicle(Vehicle v) {

        String sql = "INSERT INTO vehicles VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, v.getVehicleId());
            ps.setString(2, v.getVehicleName());
            ps.setString(3, v.getVehicleType());
            ps.setDouble(4, v.getRentPerDay());
            ps.setString(5, v.getAvailability());

            ps.executeUpdate();

            System.out.println("Vehicle inserted successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 2. Display Available Vehicles
    public void displayAvailableVehicles() {

        String sql =
            "SELECT * FROM vehicles WHERE availability = 'Available'";

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n--- AVAILABLE VEHICLES ---");

            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.println("Vehicle ID: " +
                    rs.getInt("vehicleId"));

                System.out.println("Vehicle Name: " +
                    rs.getString("vehicleName"));

                System.out.println("Vehicle Type: " +
                    rs.getString("vehicleType"));

                System.out.println("Rent Per Day: " +
                    rs.getDouble("rentPerDay"));

                System.out.println("Availability: " +
                    rs.getString("availability"));

                System.out.println("----------------------");
            }

            if (!found) {
                System.out.println("No available vehicles");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 3. Search Vehicle using ID
    public void searchVehicle(int vehicleId) {

        String sql = "SELECT * FROM vehicles WHERE vehicleId = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, vehicleId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    System.out.println("\n--- VEHICLE FOUND ---");

                    System.out.println("Vehicle ID: " +
                        rs.getInt("vehicleId"));

                    System.out.println("Vehicle Name: " +
                        rs.getString("vehicleName"));

                    System.out.println("Vehicle Type: " +
                        rs.getString("vehicleType"));

                    System.out.println("Rent Per Day: " +
                        rs.getDouble("rentPerDay"));

                    System.out.println("Availability: " +
                        rs.getString("availability"));

                } else {
                    System.out.println("Vehicle not found");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 4. Update Vehicle Availability
    public void updateAvailability(int vehicleId, String availability) {

        String sql =
            "UPDATE vehicles SET availability = ? WHERE vehicleId = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, availability);
            ps.setInt(2, vehicleId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Vehicle availability updated successfully");
            } else {
                System.out.println("Vehicle ID not found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 5. Delete Vehicle (Optional CRUD operation)
    public void deleteVehicle(int vehicleId) {

        String sql = "DELETE FROM vehicles WHERE vehicleId = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, vehicleId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Vehicle deleted successfully");
            } else {
                System.out.println("Vehicle ID not found");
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
