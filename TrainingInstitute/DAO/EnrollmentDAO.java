package TrainingInstitute.DAO;

import TrainingInstitute.DBConnection;
import TrainingInstitute.Model.*;

import java.sql.*;

public class EnrollmentDAO {

    public boolean enrollStudent(Enrollment e) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO enrollments(enrollment_id, student_id, course_id, amount_paid, enrollment_status) VALUES(?,?,?,?,?)"
        );

        ps.setInt(1, e.getEnrollmentId());
        ps.setInt(2, e.getStudentId());
        ps.setInt(3, e.getCourseId());
        ps.setDouble(4, e.getAmountPaid());
        ps.setString(5, e.getEnrollmentStatus());

        int result = ps.executeUpdate();
        con.close();

        return result > 0;
    }

    public void displayStudentCourses() throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "SELECT s.student_name, c.course_name FROM enrollments e " +
            "JOIN students s ON e.student_id=s.student_id " +
            "JOIN courses c ON e.course_id=c.course_id"
        );

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println(
                rs.getString("student_name") + " - " +
                rs.getString("course_name")
            );
        }

        con.close();
    }

    public void calculatePendingFees() throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "SELECT e.enrollment_id, s.student_name, c.course_name, " +
            "c.course_fee, e.amount_paid, (c.course_fee-e.amount_paid) AS pending_fee " +
            "FROM enrollments e " +
            "JOIN students s ON e.student_id=s.student_id " +
            "JOIN courses c ON e.course_id=c.course_id"
        );

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println(
                rs.getInt("enrollment_id") + " " +
                rs.getString("student_name") + " " +
                rs.getString("course_name") + " " +
                rs.getDouble("pending_fee")
            );
        }

        con.close();
    }

    public void totalCollectedPerCourse() throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "SELECT c.course_name, SUM(e.amount_paid) AS total_collected " +
            "FROM courses c LEFT JOIN enrollments e ON c.course_id=e.course_id " +
            "GROUP BY c.course_id, c.course_name"
        );

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println(
                rs.getString("course_name") + " - " +
                rs.getDouble("total_collected")
            );
        }

        con.close();
    }
}
