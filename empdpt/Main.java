package empdpt;

public class Main {

    public static void main(String[] args) {

        EmployeeDAO dao = new EmployeeDAO();

        // Load employees from database
        dao.loadEmployees();

        System.out.println("\n--- ALL EMPLOYEES ---");
        dao.displayEmployees();

        // Search employee
        System.out.println("\n--- SEARCH EMPLOYEE ---");
        dao.searchEmployee(103);

        // Check employee ID
        System.out.println("\n--- CHECK EMPLOYEE ID ---");
        dao.checkEmployee(102);

        // Update salary
        System.out.println("\n--- UPDATE SALARY ---");
        dao.updateSalary(101, 60000);

        // Display after updating
        System.out.println("\n--- AFTER SALARY UPDATE ---");
        dao.displayEmployees();

        // Remove employee
        System.out.println("\n--- REMOVE EMPLOYEE ---");
        dao.removeEmployee(105);

        // Display after removing
        System.out.println("\n--- AFTER REMOVING ---");
        dao.displayEmployees();

        // Display employees by department
        System.out.println("\n--- IT DEPARTMENT EMPLOYEES ---");
        dao.displayByDepartment("IT");
    }
}
