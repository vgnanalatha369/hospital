package empdpt;

import java.sql.*;
import java.util.HashMap;

public class EmployeeDAO {

    HashMap<Integer, Employee> employees = new HashMap<>();

    // 1. Retrieve employees from database and store in HashMap
    public void loadEmployees() {

        String query = "SELECT * FROM employees";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {

                int id = rs.getInt("employee_id");
                String name = rs.getString("employee_name");
                String dept = rs.getString("department");
                double salary = rs.getDouble("salary");

                Employee emp = new Employee(id, name, dept, salary);

                employees.put(id, emp);
            }

        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 2. Display all employees using entrySet()
    public void displayEmployees() {

        for (var entry : employees.entrySet()) {

            System.out.println("Employee ID: " + entry.getKey());

            entry.getValue().display();
        }
    }

    // 3. Search employee using get()
    public void searchEmployee(int id) {

        Employee emp = employees.get(id);

        if (emp != null) {
            System.out.println("Employee Found:");
            emp.display();
        }
        else {
            System.out.println("Employee not found");
        }
    }

    // 4. Check employee ID using containsKey()
    public void checkEmployee(int id) {

        if (employees.containsKey(id)) {
            System.out.println("Employee ID exists");
        }
        else {
            System.out.println("Employee ID does not exist");
        }
    }

    // 5. Update salary in database and HashMap
    public void updateSalary(int id, double newSalary) {

        String query =
            "UPDATE employees SET salary = ? WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, newSalary);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                Employee emp = employees.get(id);

                if (emp != null) {
                    emp.setSalary(newSalary);
                }

                System.out.println("Salary updated successfully");
            }
            else {
                System.out.println("Employee ID not found in database");
            }

        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 6. Remove employee using remove()
    public void removeEmployee(int id) {

        Employee emp = employees.remove(id);

        if (emp != null) {
            System.out.println("Employee removed from HashMap");
        }
        else {
            System.out.println("Employee not found");
        }
    }

    // 7. Display employees belonging to a department
    public void displayByDepartment(String department) {

        System.out.println("Employees in " + department + " department:");

        for (Employee emp : employees.values()) {

            if (emp.getDepartment().equalsIgnoreCase(department)) {
                emp.display();
            }
        }
    }
}
