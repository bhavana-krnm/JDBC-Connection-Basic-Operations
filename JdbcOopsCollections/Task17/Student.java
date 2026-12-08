package JdbcOopsCollections.Task17;

public class Student {
    private int studentId;
    private String studentName;
    private String department;
    private int marks;

    public Student(int studentId, String studentName, String department, int marks) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.marks = marks;
    }

    public Student(String studentName, String department, int marks) {
        this.studentName = studentName;
        this.department = department;
        this.marks = marks;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getDepartment() {
        return department;
    }

    public int getMarks() {
        return marks;
    }

    public void display() {
        System.out.println(studentId + " " + studentName + " " + department + " " + marks);
    }
}