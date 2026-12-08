import java.sql.*;
import java.util.Scanner;

public class Task11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/company_db";
        String user = "root";
        String password = "mysql@123Karanam";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            System.out.println("1. Display Employees by Department");
            System.out.println("2. Display Employees Earning Above 40000");
            System.out.println("3. Display Employees Earning Between 30000 and 60000");
            System.out.println("4. Display Employees Sorted by Salary");
            System.out.println("5. Display Top 5 Highest-Paid Employees");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            if(choice == 1) {
                sc.nextLine();
                System.out.print("Enter Department: ");
                String department = sc.nextLine();

                String query = "SELECT * FROM employees WHERE department=?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setString(1, department);
                ResultSet rs = ps.executeQuery();

                while(rs.next()) {
                    System.out.println(rs.getInt("employee_id") + " "
                        + rs.getString("employee_name") + " "
                        + rs.getString("designation") + " "
                        + rs.getString("department") + " "
                        + rs.getDouble("salary"));
                }

            } else if(choice == 2) {
                String query = "SELECT * FROM employees WHERE salary>?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setDouble(1, 40000);
                ResultSet rs = ps.executeQuery();

                while(rs.next()) {
                    System.out.println(rs.getInt("employee_id") + " "
                        + rs.getString("employee_name") + " "
                        + rs.getString("designation") + " "
                        + rs.getString("department") + " "
                        + rs.getDouble("salary"));
                }

            } else if(choice == 3) {
                String query = "SELECT * FROM employees WHERE salary BETWEEN ? AND ?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setDouble(1, 30000);
                ps.setDouble(2, 60000);
                ResultSet rs = ps.executeQuery();

                while(rs.next()) {
                    System.out.println(rs.getInt("employee_id") + " "
                        + rs.getString("employee_name") + " "
                        + rs.getString("designation") + " "
                        + rs.getString("department") + " "
                        + rs.getDouble("salary"));
                }

            } else if(choice == 4) {
                String query = "SELECT * FROM employees ORDER BY salary";
                PreparedStatement ps = con.prepareStatement(query);
                ResultSet rs = ps.executeQuery();

                while(rs.next()) {
                    System.out.println(rs.getInt("employee_id") + " "
                        + rs.getString("employee_name") + " "
                        + rs.getString("designation") + " "
                        + rs.getString("department") + " "
                        + rs.getDouble("salary"));
                }

            } else if(choice == 5) {
                String query = "SELECT * FROM employees ORDER BY salary DESC LIMIT ?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setInt(1, 5);
                ResultSet rs = ps.executeQuery();

                while(rs.next()) {
                    System.out.println(rs.getInt("employee_id") + " "
                        + rs.getString("employee_name") + " "
                        + rs.getString("designation") + " "
                        + rs.getString("department") + " "
                        + rs.getDouble("salary"));
                }
            }

            con.close();
        } catch(Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}