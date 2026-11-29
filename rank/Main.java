package rank;

public class Main {

    public static void main(String[] args) {

        EmployeeDAO dao = new EmployeeDAO();

        // Retrieve employees from database
        dao.loadEmployees();

        // Display salaries
        System.out.println("\n--- SALARIES IN ASCENDING ID ORDER ---");
        dao.displaySalaries();

        // Search employee salary
        System.out.println("\n--- SEARCH EMPLOYEE SALARY ---");
        dao.searchSalary(103);

        // Highest salary
        System.out.println("\n--- HIGHEST SALARY ---");
        dao.displayHighestSalary();

        // Lowest salary
        System.out.println("\n--- LOWEST SALARY ---");
        dao.displayLowestSalary();

        // Average salary
        System.out.println("\n--- AVERAGE SALARY ---");
        dao.displayAverageSalary();

        // Employees earning above 50000
        System.out.println("\n--- EMPLOYEES ABOVE 50000 ---");
        dao.displayAbove50000();

        // Update employee salary
        System.out.println("\n--- UPDATE SALARY ---");
        dao.updateSalary(102, 60000);

        // Display final salary records
        System.out.println("\n--- FINAL SALARY RECORDS ---");
        dao.displayAllRecords();
    }
}
