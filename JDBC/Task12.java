import java.sql.*;

public class Task12 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/student_db";
        String user = "root";
        String password = "mysql@123Karanam";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            String query1 = "SELECT COUNT(*) FROM students";
            PreparedStatement ps1 = con.prepareStatement(query1);
            ResultSet rs1 = ps1.executeQuery();
            if(rs1.next())
                System.out.println("Total Students: " + rs1.getInt(1));

            String query2 = "SELECT AVG(marks) FROM students";
            PreparedStatement ps2 = con.prepareStatement(query2);
            ResultSet rs2 = ps2.executeQuery();
            if(rs2.next())
                System.out.println("Average Marks: " + rs2.getDouble(1));

            String query3 = "SELECT MAX(marks), MIN(marks) FROM students";
            PreparedStatement ps3 = con.prepareStatement(query3);
            ResultSet rs3 = ps3.executeQuery();
            if(rs3.next()) {
                System.out.println("Highest Marks: " + rs3.getInt(1));
                System.out.println("Lowest Marks: " + rs3.getInt(2));
            }

            String query4 = "SELECT * FROM students WHERE marks > (SELECT AVG(marks) FROM students)";
            PreparedStatement ps4 = con.prepareStatement(query4);
            ResultSet rs4 = ps4.executeQuery();
            System.out.println("Students Above Average:");
            while(rs4.next()) {
                System.out.println(rs4.getInt("student_id") + " "
                    + rs4.getString("student_name") + " "
                    + rs4.getString("department") + " "
                    + rs4.getInt("marks"));
            }

            String query5 = "SELECT department, COUNT(*) FROM students GROUP BY department";
            PreparedStatement ps5 = con.prepareStatement(query5);
            ResultSet rs5 = ps5.executeQuery();
            System.out.println("Department-wise Student Count:");
            while(rs5.next()) {
                System.out.println(rs5.getString(1) + " " + rs5.getInt(2));
            }

            String query6 = "SELECT department, AVG(marks) FROM students GROUP BY department";
            PreparedStatement ps6 = con.prepareStatement(query6);
            ResultSet rs6 = ps6.executeQuery();
            System.out.println("Department-wise Average Marks:");
            while(rs6.next()) {
                System.out.println(rs6.getString(1) + " " + rs6.getDouble(2));
            }

            con.close();
        } catch(Exception e) {
            System.out.println(e);
        }
    }
}