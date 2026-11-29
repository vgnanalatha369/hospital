package Student;

import java.sql.*;

public class ResultDAO implements ResultOperations {

    // 1. Insert examination marks
    @Override
    public void insertResult(StudentResult s) {

        String sql = "INSERT INTO exam_results VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, s.getResultId());
            ps.setInt(2, s.getStudentId());
            ps.setString(3, s.getStudentName());
            ps.setString(4, s.getSubject());
            ps.setInt(5, s.getMarks());
            ps.setString(6, s.getResult());

            ps.executeUpdate();

            System.out.println("Result inserted successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 2. Retrieve marks using Student ID
    @Override
    public void retrieveMarks(int studentId) {

        String sql = "SELECT * FROM exam_results WHERE studentId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {

                boolean found = false;

                while (rs.next()) {
                    found = true;

                    System.out.println("\nResult ID: " +
                        rs.getInt("resultId"));

                    System.out.println("Student ID: " +
                        rs.getInt("studentId"));

                    System.out.println("Student Name: " +
                        rs.getString("studentName"));

                    System.out.println("Subject: " +
                        rs.getString("subject"));

                    System.out.println("Marks: " +
                        rs.getInt("marks"));

                    System.out.println("Result: " +
                        rs.getString("result"));
                }

                if (!found) {
                    System.out.println("No records found");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 3. Update examination marks
    @Override
    public void updateMarks(int resultId, int newMarks) {

        String sql =
            "UPDATE exam_results SET marks = ?, result = ? WHERE resultId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String status = newMarks >= 35 ? "Pass" : "Fail";

            ps.setInt(1, newMarks);
            ps.setString(2, status);
            ps.setInt(3, resultId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Marks updated successfully");
            } else {
                System.out.println("Result ID not found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 4. Display students who scored above 80
    @Override
    public void displayAbove80() {

        String sql = "SELECT * FROM exam_results WHERE marks > 80";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n--- STUDENTS SCORING ABOVE 80 ---");

            while (rs.next()) {

                System.out.println(
                    rs.getString("studentName") +
                    " | " +
                    rs.getString("subject") +
                    " | " +
                    rs.getInt("marks")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 5. Calculate average marks
    @Override
    public void calculateAverage() {

        String sql = "SELECT AVG(marks) AS average_marks FROM exam_results";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            if (rs.next()) {
                System.out.println("\nAverage Marks: " +
                    rs.getDouble("average_marks"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 6. Display highest marks
    @Override
    public void displayHighestMarks() {

        String sql = "SELECT MAX(marks) AS highest_marks FROM exam_results";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            if (rs.next()) {
                System.out.println("\nHighest Marks: " +
                    rs.getInt("highest_marks"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Optional: Delete a result (completes CRUD)
    public void deleteResult(int resultId) {

        String sql = "DELETE FROM exam_results WHERE resultId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, resultId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Result deleted successfully");
            } else {
                System.out.println("Result ID not found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
