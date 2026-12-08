import java.sql.*;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/student_db";
        String user = "root";
        String password = "mysql@123Karanam";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            String query = "INSERT INTO students(student_name,email,department,marks) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);

            for(int i=1;i<=5;i++) {
                System.out.println("Enter Student Details:");

                System.out.print("Student Name: ");
                String name = sc.next();

                System.out.print("Email: ");
                String email = sc.next();

                System.out.print("Department: ");
                String dept = sc.next();

                System.out.print("Marks: ");
                double marks = sc.nextDouble();

                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, dept);
                ps.setDouble(4, marks);

                int result = ps.executeUpdate();

                if(result > 0) {
                    System.out.println("Student Record Inserted Successfully");
                } else {
                    System.out.println("Insertion Failed");
                }
            }

            con.close();
            ps.close();
        } catch(Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}