package Student;

public class Main {

    public static void main(String[] args) {

        // Polymorphism
        ResultOperations operations = new ResultDAO();

        // Creating StudentResult objects
        StudentResult s1 = new StudentResult(
            1, 101, "Rahul", "Java", 90, "Pass"
        );

        StudentResult s2 = new StudentResult(
            2, 102, "Priya", "Python", 85, "Pass"
        );

        StudentResult s3 = new StudentResult(
            3, 103, "Arun", "SQL", 70, "Pass"
        );

        StudentResult s4 = new StudentResult(
            4, 104, "Sneha", "Java", 95, "Pass"
        );

        StudentResult s5 = new StudentResult(
            5, 105, "Kiran", "Python", 30, "Fail"
        );

        // Insert results
        operations.insertResult(s1);
        operations.insertResult(s2);
        operations.insertResult(s3);
        operations.insertResult(s4);
        operations.insertResult(s5);

        // Retrieve marks using student ID
        System.out.println("\n--- SEARCH STUDENT ---");
        operations.retrieveMarks(101);

        // Update marks
        System.out.println("\n--- UPDATE MARKS ---");
        operations.updateMarks(3, 88);

        // Display students scoring above 80
        operations.displayAbove80();

        // Calculate average marks
        operations.calculateAverage();

        // Display highest marks
        operations.displayHighestMarks();
    }
}
