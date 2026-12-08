package JdbcOopsCollections.Task17;

import java.sql.*;
import java.util.ArrayList;

public class StudentDAO {

    public ArrayList<Student> getAllStudents() throws Exception {
        ArrayList<Student> students = new ArrayList<>();

        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM students");

        while(rs.next()) {
            Student s = new Student(
                rs.getInt("student_id"),
                rs.getString("student_name"),
                rs.getString("department"),
                rs.getInt("marks")
            );

            students.add(s);
        }

        con.close();
        return students;
    }

    public void insertStudent(Student s) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "INSERT INTO students(student_name,department,marks) VALUES(?,?,?)";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, s.getStudentName());
        ps.setString(2, s.getDepartment());
        ps.setInt(3, s.getMarks());

        ps.executeUpdate();

        System.out.println("Student Inserted Successfully");
        con.close();
    }
}