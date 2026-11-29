package university;

package dao;

import java.sql.*;
import java.util.*;

import model.Student;
import model.StudentMarks;
import util.DBConnection;

public class StudentDAO {

    // 1. Retrieve all students
    public ArrayList<Student> getAllStudents() throws SQLException {

        ArrayList<Student> students = new ArrayList<>();

        String sql = "SELECT * FROM students ORDER BY student_id";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Student student = new Student(
                    rs.getInt("student_id"),
                    rs.getString("student_name"),
                    rs.getString("department"),
                    rs.getInt("age")
                );

                students.add(student);
            }
        }

        return students;
    }

    // 2. Retrieve all student marks
    public ArrayList<StudentMarks> getAllMarks() throws SQLException {

        ArrayList<StudentMarks> marksList = new ArrayList<>();

        String sql = "SELECT * FROM marks ORDER BY mark_id";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                StudentMarks marks = new StudentMarks(
                    rs.getInt("mark_id"),
                    rs.getInt("student_id"),
                    rs.getString("subject"),
                    rs.getInt("marks")
                );

                marksList.add(marks);
            }
        }

        return marksList;
    }

    // 3. Insert a new student
    public void insertStudent(Student student) throws SQLException {

        String sql = "INSERT INTO students VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, student.getStudentId());
            ps.setString(2, student.getStudentName());
            ps.setString(3, student.getDepartment());
            ps.setInt(4, student.getAge());

            ps.executeUpdate();

            System.out.println("Student inserted successfully.");
        }
    }

    // 4. Update student marks
    public boolean updateMarks(int markId, int newMarks)
            throws SQLException {

        String sql = "UPDATE marks SET marks = ? WHERE mark_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, newMarks);
            ps.setInt(2, markId);

            int rows = ps.executeUpdate();

            return rows > 0;
        }
    }

    // 5. Delete student and their marks
    public boolean deleteStudent(int studentId) throws SQLException {

        String deleteMarks = "DELETE FROM marks WHERE student_id = ?";
        String deleteStudent = "DELETE FROM students WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try (
                PreparedStatement ps1 = con.prepareStatement(deleteMarks);
                PreparedStatement ps2 = con.prepareStatement(deleteStudent)
            ) {

                ps1.setInt(1, studentId);
                ps1.executeUpdate();

                ps2.setInt(1, studentId);
                int rows = ps2.executeUpdate();

                con.commit();

                return rows > 0;

            } catch (SQLException e) {

                con.rollback();
                throw e;

            } finally {

                con.setAutoCommit(true);
            }
        }
    }
}
