package university;

package model;

public class StudentMarks {

    private int markId;
    private int studentId;
    private String subject;
    private int marks;

    // Constructor
    public StudentMarks(int markId, int studentId,
                        String subject, int marks) {

        this.markId = markId;
        this.studentId = studentId;
        this.subject = subject;
        this.marks = marks;
    }

    // Getters
    public int getMarkId() {
        return markId;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getSubject() {
        return subject;
    }

    public int getMarks() {
        return marks;
    }

    // Setter
    public void setMarks(int marks) {
        this.marks = marks;
    }

    // Display marks
    public void display() {
        System.out.println(
            markId + " | " + studentId + " | " +
            subject + " | " + marks
        );
    }
}
