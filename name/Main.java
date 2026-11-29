package name;

public class Main {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        // Retrieve student names from database
        dao.loadStudents();

        // Display all unique names
        System.out.println("\n--- ALL STUDENT NAMES ---");
        dao.displayStudents();

        // Search student
        System.out.println("\n--- SEARCH STUDENT ---");
        dao.searchStudent("Ravi");

        // Add new student name
        System.out.println("\n--- ADD STUDENT ---");
        dao.addStudent("Rahul");

        // Display after adding
        System.out.println("\n--- AFTER ADDING ---");
        dao.displayStudents();

        // Remove student name
        System.out.println("\n--- REMOVE STUDENT ---");
        dao.removeStudent("Kiran");

        // Display after removing
        System.out.println("\n--- AFTER REMOVING ---");
        dao.displayStudents();

        // Display total unique names
        System.out.println("\n--- STUDENT COUNT ---");
        dao.displayCount();
    }
}
