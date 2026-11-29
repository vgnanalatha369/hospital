package name;

import java.sql.*;
import java.util.LinkedHashSet;

public class StudentDAO {

    LinkedHashSet<String> students = new LinkedHashSet<>();

    // 1. Retrieve student names from MySQL
    public void loadStudents() {

        String query = "SELECT student_name FROM students";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {

                String name = rs.getString("student_name");

                // Add name to LinkedHashSet
                students.add(name);
            }

            System.out.println("Student names retrieved successfully");

        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 2. Display all student names
    public void displayStudents() {

        System.out.println("Student Names:");

        for (String name : students) {
            System.out.println(name);
        }
    }

    // 3. Search student using contains()
    public void searchStudent(String name) {

        if (students.contains(name)) {
            System.out.println(name + " exists");
        }
        else {
            System.out.println(name + " does not exist");
        }
    }

    // 4. Add a new student name
    public void addStudent(String name) {

        if (students.add(name)) {
            System.out.println(name + " added successfully");
        }
        else {
            System.out.println(name + " already exists");
        }
    }

    // 5. Remove a student name
    public void removeStudent(String name) {

        if (students.remove(name)) {
            System.out.println(name + " removed successfully");
        }
        else {
            System.out.println(name + " not found");
        }
    }

    // 6. Display total unique student names
    public void displayCount() {

        System.out.println(
            "Total Unique Students: " + students.size()
        );
    }
}
