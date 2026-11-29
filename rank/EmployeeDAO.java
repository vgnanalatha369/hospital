package rank;

import java.sql.*;
import java.util.*;

public class EmployeeDAO {

    TreeMap<Integer, Double> salaryMap = new TreeMap<>();

    ArrayList<Employee> employeeList = new ArrayList<>();

    // 1. Retrieve employee records from MySQL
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

                // Store complete employee object in ArrayList
                employeeList.add(emp);

                // Store employee ID and salary in TreeMap
                salaryMap.put(id, salary);
            }

            System.out.println("Employee records retrieved successfully");

        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 2. Display salaries in ascending employee ID order
    public void displaySalaries() {

        for (Map.Entry<Integer, Double> entry : salaryMap.entrySet()) {

            System.out.println(
                "Employee ID: " + entry.getKey() +
                " Salary: ₹" + entry.getValue()
            );
        }
    }

    // 3. Search employee salary using employee ID
    public void searchSalary(int id) {

        if (salaryMap.containsKey(id)) {

            System.out.println(
                "Employee Salary: ₹" + salaryMap.get(id)
            );
        }
        else {
            System.out.println("Employee ID not found");
        }
    }

    // 4. Display highest salary
    public void displayHighestSalary() {

        if (!salaryMap.isEmpty()) {

            double highest = Collections.max(salaryMap.values());

            System.out.println("Highest Salary: ₹" + highest);
        }
    }

    // 5. Display lowest salary
    public void displayLowestSalary() {

        if (!salaryMap.isEmpty()) {

            double lowest = Collections.min(salaryMap.values());

            System.out.println("Lowest Salary: ₹" + lowest);
        }
    }

    // 6. Calculate average salary
    public void displayAverageSalary() {

        if (!salaryMap.isEmpty()) {

            double total = 0;

            for (double salary : salaryMap.values()) {
                total = total + salary;
            }

            double average = total / salaryMap.size();

            System.out.println("Average Salary: ₹" + average);
        }
    }

    // 7. Display employees earning above ₹50,000
    public void displayAbove50000() {

        System.out.println("Employees earning above ₹50000:");

        for (Employee emp : employeeList) {

            if (emp.getSalary() > 50000) {
                emp.display();
            }
        }
    }

    // 8. Update salary in MySQL and TreeMap
    public void updateSalary(int id, double newSalary) {

        String query =
            "UPDATE employees SET salary = ? WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, newSalary);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                // Update TreeMap
                salaryMap.put(id, newSalary);

                // Update corresponding Employee object
                for (Employee emp : employeeList) {

                    if (emp.getEmployeeId() == id) {
                        emp.setSalary(newSalary);
                        break;
                    }
                }

                System.out.println("Salary updated successfully");
            }
            else {
                System.out.println("Employee ID not found");
            }

        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 9. Display all employee salary records
    public void displayAllRecords() {

        System.out.println("Employee ID       Salary");

        for (Map.Entry<Integer, Double> entry : salaryMap.entrySet()) {

            System.out.println(
                entry.getKey() + "               ₹" + entry.getValue()
            );
        }
    }
}
