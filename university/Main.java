package university;

import java.util.*;

import model.Student;
import model.StudentMarks;
import dao.StudentDAO;

public class Main {

    public static void main(String[] args) {

        try {

            StudentDAO dao = new StudentDAO();

            // Retrieve students and marks from MySQL
            ArrayList<Student> students = dao.getAllStudents();
            ArrayList<StudentMarks> marksList = dao.getAllMarks();

            // Create collections
            HashSet<String> departments = new HashSet<>();
            HashMap<Integer, String> studentMap = new HashMap<>();
            TreeSet<Integer> uniqueMarks = new TreeSet<>();

            // Store student details in collections
            for (Student student : students) {

                departments.add(student.getDepartment());

                studentMap.put(
                    student.getStudentId(),
                    student.getStudentName()
                );
            }

            // Store unique sorted marks
            for (StudentMarks marks : marksList) {
                uniqueMarks.add(marks.getMarks());
            }

            // 1. Display all students using ArrayList
            System.out.println("\n========== ALL STUDENTS ==========");

            for (Student student : students) {
                student.display();
            }

            // 2. Search student using HashMap
            System.out.println("\n========== SEARCH STUDENT ==========");

            int searchId = 101;

            if (studentMap.containsKey(searchId)) {
                System.out.println(
                    "Student Found: " + studentMap.get(searchId)
                );
            } else {
                System.out.println("Student not found.");
            }

            // 3. Display unique departments
            System.out.println("\n========== UNIQUE DEPARTMENTS ==========");

            for (String department : departments) {
                System.out.println(department);
            }

            // 4. Display unique marks in ascending order
            System.out.println("\n========== UNIQUE MARKS ==========");

            for (Integer mark : uniqueMarks) {
                System.out.println(mark);
            }

            // 5. Calculate average marks
            System.out.println("\n========== AVERAGE MARKS ==========");

            int total = 0;

            for (StudentMarks marks : marksList) {
                total += marks.getMarks();
            }

            if (!marksList.isEmpty()) {

                double average = (double) total / marksList.size();

                System.out.println("Average Marks: " + average);

            } else {
                System.out.println("No marks available.");
            }

            // 6. Display students who scored above 80
            System.out.println("\n========== STUDENTS SCORING ABOVE 80 ==========");

            for (StudentMarks marks : marksList) {

                if (marks.getMarks() > 80) {

                    String name = studentMap.get(marks.getStudentId());

                    if (name != null) {
                        System.out.println(
                            name + " | " + marks.getSubject() +
                            " | " + marks.getMarks()
                        );
                    }
                }
            }

            // 7. Update marks in MySQL and collections
            System.out.println("\n========== UPDATE STUDENT MARKS ==========");

            int updateMarkId = 1;
            int newMarks = 98;

            boolean updated = dao.updateMarks(updateMarkId, newMarks);

            if (updated) {

                // Update corresponding ArrayList object
                for (StudentMarks marks : marksList) {

                    if (marks.getMarkId() == updateMarkId) {
                        marks.setMarks(newMarks);
                        break;
                    }
                }

                // Rebuild TreeSet to reflect updated marks
                uniqueMarks.clear();

                for (StudentMarks marks : marksList) {
                    uniqueMarks.add(marks.getMarks());
                }

                System.out.println("Marks updated successfully.");

            } else {
                System.out.println("Mark record not found.");
            }

            // 8. Delete student from MySQL and collections
            System.out.println("\n========== DELETE STUDENT ==========");

            int deleteId = 104;

            boolean deleted = dao.deleteStudent(deleteId);

            if (deleted) {

                // Remove from ArrayList
                students.removeIf(
                    student -> student.getStudentId() == deleteId
                );

                // Remove from HashMap
                studentMap.remove(deleteId);

                // Remove that student's marks
                marksList.removeIf(
                    marks -> marks.getStudentId() == deleteId
                );

                // Rebuild departments and unique marks
                departments.clear();
                uniqueMarks.clear();

                for (Student student : students) {
                    departments.add(student.getDepartment());
                }

                for (StudentMarks marks : marksList) {
                    uniqueMarks.add(marks.getMarks());
                }

                System.out.println("Student deleted successfully.");

            } else {
                System.out.println("Student not found.");
            }

            // 9. Generate complete academic report
            System.out.println("\n========== COMPLETE ACADEMIC REPORT ==========");

            for (Student student : students) {

                System.out.println("\nStudent ID: " + student.getStudentId());
                System.out.println("Student Name: " + student.getStudentName());
                System.out.println("Department: " + student.getDepartment());
                System.out.println("Age: " + student.getAge());

                int studentTotal = 0;
                int subjectCount = 0;

                System.out.println("Subject-wise Marks:");

                for (StudentMarks marks : marksList) {

                    if (marks.getStudentId() == student.getStudentId()) {

                        System.out.println(
                            marks.getSubject() + " : " + marks.getMarks()
                        );

                        studentTotal += marks.getMarks();
                        subjectCount++;
                    }
                }

                if (subjectCount > 0) {

                    double studentAverage =
                        (double) studentTotal / subjectCount;

                    System.out.println("Average: " + studentAverage);

                } else {
                    System.out.println("No marks available.");
                }
            }

            // Final unique departments
            System.out.println("\nFinal Departments: " + departments);

            // Final unique marks
            System.out.println("Final Unique Marks: " + uniqueMarks);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
