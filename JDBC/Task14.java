import java.sql.*;
import java.util.Scanner;

public class Task14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/company_db";
        String user = "root";
        String password = "mysql@123Karanam";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            String query = "INSERT INTO employees(employee_name,designation,department,salary) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);

            for(int i=1;i<=10;i++) {
                System.out.println("Enter Employee " + i + " Details:");

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Designation: ");
                String designation = sc.nextLine();

                System.out.print("Enter Department: ");
                String department = sc.nextLine();

                System.out.print("Enter Salary: ");
                double salary = sc.nextDouble();
                sc.nextLine();

                ps.setString(1, name);
                ps.setString(2, designation);
                ps.setString(3, department);
                ps.setDouble(4, salary);

                ps.addBatch();
            }

            try {
                int[] result = ps.executeBatch();
                int count = 0;

                for(int i=0;i<result.length;i++) {
                    if(result[i] == 1 || result[i] == Statement.SUCCESS_NO_INFO)
                        count++;
                }

                System.out.println("Successfully Processed Records: " + count);

            } catch(BatchUpdateException e) {
                int[] result = e.getUpdateCounts();
                int count = 0;

                for(int i=0;i<result.length;i++) {
                    if(result[i] == 1 || result[i] == Statement.SUCCESS_NO_INFO)
                        count++;
                }

                System.out.println("Successfully Processed Records: " + count);
                System.out.println("Batch Insertion Failed: " + e.getMessage());
            }

            con.close();
        } catch(Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}