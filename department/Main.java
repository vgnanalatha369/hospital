package department;

public class Main {

    public static void main(String[] args) {

        EmployeeDAO dao = new EmployeeDAO();

        // Creating Department objects
        Department d1 = new Department(1, "Development");
        Department d2 = new Department(2, "Testing");
        Department d3 = new Department(3, "Management");

        // Creating Employee objects
        Developer dev = new Developer(
            101, "Rahul", 50000, d1
        );

        Tester tester = new Tester(
            102, "Priya", 40000, d2
        );

        Manager manager = new Manager(
            103, "Arun", 80000, d3
        );

        // Insert employees into database
        dao.insertEmployee(dev);
        dao.insertEmployee(tester);
        dao.insertEmployee(manager);

        // Display employees department-wise
        dao.displayDepartmentWise();

        // Search employee using ID
        dao.searchEmployee(101);

        // Display employee names and department names
        dao.displayEmployeeDepartmentNames();

        // Polymorphism
        Employee[] employees = {dev, tester, manager};

        System.out.println("\n--- EMPLOYEE BONUS DETAILS ---");

        for (Employee e : employees) {

            System.out.println("Employee: " +
                e.getEmployeeName());

            System.out.println("Salary: " +
                e.getSalary());

            System.out.println("Bonus: " +
                e.calculateBonus());

            System.out.println("----------------------");
        }

        dao.closeConnection();
    }
}