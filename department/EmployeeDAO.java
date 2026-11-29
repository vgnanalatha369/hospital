package department;

import java.sql.*;

public class EmployeeDAO {

    private Connection con;

    public EmployeeDAO() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/depart_db",
                "root",
                "Admin@123"
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Insert Employee
    public void insertEmployee(Employee e) {

        String sql = "INSERT INTO employees VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, e.getEmployeeId());
            ps.setString(2, e.getEmployeeName());
            ps.setDouble(3, e.getSalary());
            ps.setInt(4, e.getDepartment().getDepartmentId());
            ps.setString(5, e.getClass().getSimpleName());

            ps.executeUpdate();

            System.out.println("Employee inserted successfully");

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    // Display employees department-wise
    public void displayDepartmentWise() {

        String sql =
            "SELECT d.department_name, e.employee_id, " +
            "e.employee_name, e.salary, e.employee_type " +
            "FROM employees e " +
            "INNER JOIN departments d " +
            "ON e.department_id = d.department_id " +
            "ORDER BY d.department_id";

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n--- EMPLOYEES DEPARTMENT-WISE ---");

            while (rs.next()) {

                System.out.println("Department: " +
                    rs.getString("department_name"));

                System.out.println("Employee ID: " +
                    rs.getInt("employee_id"));

                System.out.println("Employee Name: " +
                    rs.getString("employee_name"));

                System.out.println("Salary: " +
                    rs.getDouble("salary"));

                System.out.println("Type: " +
                    rs.getString("employee_type"));

                System.out.println("----------------------");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Search Employee using ID
    public void searchEmployee(int employeeId) {

        String sql =
            "SELECT e.employee_id, e.employee_name, e.salary, " +
            "e.employee_type, d.department_name " +
            "FROM employees e " +
            "INNER JOIN departments d " +
            "ON e.department_id = d.department_id " +
            "WHERE e.employee_id = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employeeId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    System.out.println("\n--- EMPLOYEE FOUND ---");

                    System.out.println("ID: " +
                        rs.getInt("employee_id"));

                    System.out.println("Name: " +
                        rs.getString("employee_name"));

                    System.out.println("Salary: " +
                        rs.getDouble("salary"));

                    System.out.println("Type: " +
                        rs.getString("employee_type"));

                    System.out.println("Department: " +
                        rs.getString("department_name"));

                } else {
                    System.out.println("Employee not found");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Display employee names with department names using JOIN
    public void displayEmployeeDepartmentNames() {

        String sql =
            "SELECT e.employee_name, d.department_name " +
            "FROM employees e " +
            "INNER JOIN departments d " +
            "ON e.department_id = d.department_id";

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n--- EMPLOYEE AND DEPARTMENT NAMES ---");

            while (rs.next()) {

                System.out.println(
                    rs.getString("employee_name") +
                    " - " +
                    rs.getString("department_name")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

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
