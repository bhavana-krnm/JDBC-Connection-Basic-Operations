import java.sql.*;
import java.util.Scanner;

public class Task10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/vehicle_db";
        String user = "root";
        String password = "mysql@123Karanam";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            System.out.println("1. Register Vehicle Service");
            System.out.println("2. Display All Service Records");
            System.out.println("3. Search by Vehicle Number");
            System.out.println("4. Update Service Status");
            System.out.println("5. Update Service Charges");
            System.out.println("6. Delete Completed Service Records");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            if(choice == 1) {
                sc.nextLine();
                System.out.print("Enter Customer Name: ");
                String name = sc.nextLine();
                System.out.print("Enter Vehicle Number: ");
                String number = sc.nextLine();
                System.out.print("Enter Vehicle Model: ");
                String model = sc.nextLine();
                System.out.print("Enter Service Type: ");
                String type = sc.nextLine();
                System.out.print("Enter Service Charge: ");
                double charge = sc.nextDouble();
                sc.nextLine();
                System.out.print("Enter Service Status: ");
                String status = sc.nextLine();

                String query = "INSERT INTO vehicle_services(customer_name,vehicle_number,vehicle_model,service_type,service_charge,service_status) VALUES(?,?,?,?,?,?)";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setString(1, name);
                ps.setString(2, number);
                ps.setString(3, model);
                ps.setString(4, type);
                ps.setDouble(5, charge);
                ps.setString(6, status);

                int result = ps.executeUpdate();
                if(result > 0) System.out.println("Service Registered Successfully");

            } else if(choice == 2) {
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM vehicle_services");

                while(rs.next()) {
                    System.out.println(rs.getInt("service_id") + " "
                        + rs.getString("customer_name") + " "
                        + rs.getString("vehicle_number") + " "
                        + rs.getString("vehicle_model") + " "
                        + rs.getString("service_type") + " "
                        + rs.getDouble("service_charge") + " "
                        + rs.getString("service_status"));
                }

            } else if(choice == 3) {
                sc.nextLine();
                System.out.print("Enter Vehicle Number: ");
                String number = sc.nextLine();

                String query = "SELECT * FROM vehicle_services WHERE vehicle_number=?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setString(1, number);
                ResultSet rs = ps.executeQuery();

                if(rs.next()) {
                    System.out.println(rs.getInt("service_id") + " "
                        + rs.getString("customer_name") + " "
                        + rs.getString("vehicle_number") + " "
                        + rs.getString("vehicle_model") + " "
                        + rs.getString("service_type") + " "
                        + rs.getDouble("service_charge") + " "
                        + rs.getString("service_status"));
                } else {
                    System.out.println("Service Record Not Found");
                }

            } else if(choice == 4) {
                System.out.print("Enter Service ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter New Service Status: ");
                String status = sc.nextLine();

                String query = "UPDATE vehicle_services SET service_status=? WHERE service_id=?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setString(1, status);
                ps.setInt(2, id);

                int result = ps.executeUpdate();
                if(result > 0) System.out.println("Service Status Updated Successfully");
                else System.out.println("Service Record Not Found");

            } else if(choice == 5) {
                System.out.print("Enter Service ID: ");
                int id = sc.nextInt();
                System.out.print("Enter New Service Charge: ");
                double charge = sc.nextDouble();

                String query = "UPDATE vehicle_services SET service_charge=? WHERE service_id=?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setDouble(1, charge);
                ps.setInt(2, id);

                int result = ps.executeUpdate();
                if(result > 0) System.out.println("Service Charge Updated Successfully");
                else System.out.println("Service Record Not Found");

            } else if(choice == 6) {
                String query = "DELETE FROM vehicle_services WHERE service_status='Completed'";
                PreparedStatement ps = con.prepareStatement(query);

                int result = ps.executeUpdate();
                System.out.println(result + " Completed Service Records Deleted");
            }

            con.close();
        } catch(Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}