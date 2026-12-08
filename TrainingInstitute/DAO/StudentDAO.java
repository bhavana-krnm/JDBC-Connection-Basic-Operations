package TrainingInstitute.DAO;

import java.sql.*;
import java.util.ArrayList;

import TrainingInstitute.DBConnection;
import TrainingInstitute.Model.*;

public class StudentDAO {

    public ArrayList<Student> getAllStudents() throws Exception {
        ArrayList<Student> students = new ArrayList<>();

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement("SELECT * FROM students");
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            students.add(new Student(
                rs.getInt("student_id"),
                rs.getString("student_name"),
                rs.getString("email"),
                rs.getString("phone"),
                rs.getString("department")
            ));
        }

        con.close();
        return students;
    }

    public boolean insertStudent(Student s) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO students(student_id, student_name, email, phone, department) VALUES(?,?,?,?,?)"
        );

        ps.setInt(1, s.getStudentId());
        ps.setString(2, s.getStudentName());
        ps.setString(3, s.getEmail());
        ps.setString(4, s.getPhone());
        ps.setString(5, s.getDepartment());

        int result = ps.executeUpdate();
        con.close();

        return result > 0;
    }

    public boolean searchStudent(int id) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM students WHERE student_id=?"
        );

        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        boolean found = false;

        if (rs.next()) {
            new Student(
                rs.getInt("student_id"),
                rs.getString("student_name"),
                rs.getString("email"),
                rs.getString("phone"),
                rs.getString("department")
            ).display();

            found = true;
        }

        con.close();
        return found;
    }

    public boolean updateStudent(Student s) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "UPDATE students SET student_name=?, email=?, phone=?, department=? WHERE student_id=?"
        );

        ps.setString(1, s.getStudentName());
        ps.setString(2, s.getEmail());
        ps.setString(3, s.getPhone());
        ps.setString(4, s.getDepartment());
        ps.setInt(5, s.getStudentId());

        int result = ps.executeUpdate();
        con.close();

        return result > 0;
    }

    public boolean deleteStudent(int id) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "DELETE FROM students WHERE student_id=?"
        );

        ps.setInt(1, id);

        int result = ps.executeUpdate();
        con.close();

        return result > 0;
    }
}