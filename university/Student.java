package university;

package model;

public class Student {

    private int studentId;
    private String studentName;
    private String department;
    private int age;

    // Constructor
    public Student(int studentId, String studentName,
                   String department, int age) {

        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.age = age;
    }

    // Getters
    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getDepartment() {
        return department;
    }

    public int getAge() {
        return age;
    }

    // Setters
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // Display student details
    public void display() {
        System.out.println(
            studentId + " | " + studentName + " | " +
            department + " | " + age
        );
    }
}
