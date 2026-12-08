import java.sql.*;
import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/company_db";
        String user = "root";
        String password = "mysql@123Karanam";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Salary: ");
            double salary = sc.nextDouble();

            String query = "UPDATE employees SET salary=? WHERE employee_id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            int result = ps.executeUpdate();

            if(result > 0) {
                System.out.println("Salary Updated Successfully");
            } else {
                System.out.println("Employee Not Found. Update Failed");
            }

            con.close();
            ps.close();

        } catch(Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}