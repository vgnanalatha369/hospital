package customer;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        try {
            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/custom_db",
                "root",
                "Admin@123"
            );
        }
        catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
