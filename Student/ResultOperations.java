package Student;

public interface ResultOperations {

    void insertResult(StudentResult s);

    void retrieveMarks(int studentId);

    void updateMarks(int resultId, int newMarks);

    void displayAbove80();

    void calculateAverage();

    void displayHighestMarks();
}
