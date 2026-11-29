package Management;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        // Retrieve all students from MySQL
        ArrayList<Student> students = dao.getAllStudents();

        // 1. Display all students using enhanced for loop
        System.out.println("\n--- ALL STUDENTS ---");

        for (Student s : students) {
            s.display();
        }

        // 2. Search student using ID
        int searchId = 101;
        boolean found = false;

        System.out.println("\n--- SEARCH STUDENT ---");

        for (Student s : students) {

            if (s.getStudentId() == searchId) {
                s.display();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found");
        }

        // 3. Display students by department
        String searchDepartment = "CSE";

        System.out.println("\n--- CSE STUDENTS ---");

        for (Student s : students) {

            if (s.getDepartment().equalsIgnoreCase(searchDepartment)) {
                s.display();
            }
        }

        // 4. Update student marks
        System.out.println("\n--- UPDATE MARKS ---");

        dao.updateMarks(students, 103, 88.5);

        // Display updated student list
        System.out.println("\n--- AFTER MARKS UPDATE ---");

        for (Student s : students) {
            s.display();
        }

        // 5. Insert a new student
        System.out.println("\n--- INSERT STUDENT ---");

        Student newStudent = new Student(
            106, "Ravi", "CSE", 20, 91.5
        );

        dao.insertStudent(newStudent, students);

        // 6. Delete student
        System.out.println("\n--- DELETE STUDENT ---");

        dao.deleteStudent(students, 105);

        // 7. Display total number of students
        System.out.println("\nTotal Students: " + students.size());

        // Display final ArrayList
        System.out.println("\n--- FINAL STUDENT LIST ---");

        for (Student s : students) {
            s.display();
        }
    }
}