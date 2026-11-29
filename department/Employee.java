package department;

public class Employee {

    private int employeeId;
    private String employeeName;
    private double salary;
    private Department department;

    public Employee(int employeeId, String employeeName,
                    double salary, Department department) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.salary = salary;
        this.department = department;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public double getSalary() {
        return salary;
    }

    public Department getDepartment() {
        return department;
    }

    public double calculateBonus() {
        return salary * 0.05;
    }
}
