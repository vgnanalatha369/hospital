package Management;

import java.sql.*;
import java.util.ArrayList;

public class StudentDAO {

    // 1. Retrieve all students and store in ArrayList
    public ArrayList<Student> getAllStudents() {

        ArrayList<Student> students = new ArrayList<>();

        String sql = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Student s = new Student(
                    rs.getInt("student_id"),
                    rs.getString("student_name"),
                    rs.getString("department"),
                    rs.getInt("age"),
                    rs.getDouble("marks")
                );

                students.add(s);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return students;
    }

    // 2. Insert student into database and ArrayList
    public void insertStudent(Student s, ArrayList<Student> students) {

        String sql = "INSERT INTO students VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, s.getStudentId());
            ps.setString(2, s.getStudentName());
            ps.setString(3, s.getDepartment());
            ps.setInt(4, s.getAge());
            ps.setDouble(5, s.getMarks());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                students.add(s);
                System.out.println("Student inserted successfully");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 3. Update marks in database and ArrayList
    public void updateMarks(ArrayList<Student> students,
                            int studentId, double newMarks) {

        String sql =
            "UPDATE students SET marks = ? WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, newMarks);
            ps.setInt(2, studentId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                // Update corresponding object in ArrayList
                for (Student s : students) {

                    if (s.getStudentId() == studentId) {
                        s.setMarks(newMarks);
                        break;
                    }
                }

                System.out.println("Marks updated successfully");

            } else {
                System.out.println("Student ID not found in database");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 4. Delete student from database and ArrayList
    public void deleteStudent(ArrayList<Student> students,
                              int studentId) {

        String sql = "DELETE FROM students WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                // Remove corresponding object from ArrayList
                students.removeIf(
                    s -> s.getStudentId() == studentId
                );

                System.out.println("Student deleted successfully");

            } else {
                System.out.println("Student ID not found in database");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
