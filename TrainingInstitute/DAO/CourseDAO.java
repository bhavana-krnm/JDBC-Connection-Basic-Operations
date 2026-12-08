package TrainingInstitute.DAO;

import java.sql.*;
import java.util.HashMap;

import TrainingInstitute.DBConnection;
import TrainingInstitute.Model.*;

public class CourseDAO {

    public HashMap<Integer, Course> getAllCourses() throws Exception {
        HashMap<Integer, Course> courses = new HashMap<>();

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement("SELECT * FROM courses");
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Course c = new Course(
                rs.getInt("course_id"),
                rs.getString("course_name"),
                rs.getDouble("course_fee"),
                rs.getInt("duration")
            );

            courses.put(c.getCourseId(), c);
        }

        con.close();
        return courses;
    }

    public boolean insertCourse(Course c) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO courses(course_id, course_name, course_fee, duration) VALUES(?,?,?,?)"
        );

        ps.setInt(1, c.getCourseId());
        ps.setString(2, c.getCourseName());
        ps.setDouble(3, c.getCourseFee());
        ps.setInt(4, c.getDuration());

        int result = ps.executeUpdate();
        con.close();

        return result > 0;
    }

    public boolean displayCourses() throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement("SELECT * FROM courses");
        ResultSet rs = ps.executeQuery();

        boolean found = false;

        while (rs.next()) {
            new Course(
                rs.getInt("course_id"),
                rs.getString("course_name"),
                rs.getDouble("course_fee"),
                rs.getInt("duration")
            ).display();

            found = true;
        }

        con.close();
        return found;
    }
}