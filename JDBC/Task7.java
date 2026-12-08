import java.sql.*;
import java.util.Scanner;

public class Task7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/hospital_db";
        String user = "root";
        String password = "mysql@123Karanam";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            System.out.println("1. Register Patient");
            System.out.println("2. Display All Patients");
            System.out.println("3. Search Patient by ID");
            System.out.println("4. Update Doctor and Fee");
            System.out.println("5. Delete Patient");
            System.out.println("6. Search Patients by Doctor");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            if(choice == 1) {
                sc.nextLine();

                System.out.print("Enter Patient Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Age: ");
                int age = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Disease: ");
                String disease = sc.nextLine();

                System.out.print("Enter Doctor Name: ");
                String doctor = sc.nextLine();

                System.out.print("Enter Consultation Fee: ");
                double fee = sc.nextDouble();

                String query = "INSERT INTO patients(patient_name,age,disease,doctor_name,consultation_fee) VALUES(?,?,?,?,?)";
                PreparedStatement ps = con.prepareStatement(query);

                ps.setString(1, name);
                ps.setInt(2, age);
                ps.setString(3, disease);
                ps.setString(4, doctor);
                ps.setDouble(5, fee);

                int result = ps.executeUpdate();

                if(result > 0) {
                    System.out.println("Patient Registered Successfully");
                }
            }

            else if(choice == 2) {
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM patients");

                while(rs.next()) {
                    System.out.println(rs.getInt("patient_id") + " "
                        + rs.getString("patient_name") + " "
                        + rs.getInt("age") + " "
                        + rs.getString("disease") + " "
                        + rs.getString("doctor_name") + " "
                        + rs.getDouble("consultation_fee"));
                }
            }

            else if(choice == 3) {
                System.out.print("Enter Patient ID: ");
                int id = sc.nextInt();

                String query = "SELECT * FROM patients WHERE patient_id=?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setInt(1, id);

                ResultSet rs = ps.executeQuery();

                if(rs.next()) {
                    System.out.println(rs.getInt("patient_id") + " "
                        + rs.getString("patient_name") + " "
                        + rs.getInt("age") + " "
                        + rs.getString("disease") + " "
                        + rs.getString("doctor_name") + " "
                        + rs.getDouble("consultation_fee"));
                } else {
                    System.out.println("Patient Not Found");
                }
            }

            else if(choice == 4) {
                System.out.print("Enter Patient ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter New Doctor Name: ");
                String doctor = sc.nextLine();

                System.out.print("Enter New Consultation Fee: ");
                double fee = sc.nextDouble();

                String query = "UPDATE patients SET doctor_name=?, consultation_fee=? WHERE patient_id=?";
                PreparedStatement ps = con.prepareStatement(query);

                ps.setString(1, doctor);
                ps.setDouble(2, fee);
                ps.setInt(3, id);

                int result = ps.executeUpdate();

                if(result > 0) {
                    System.out.println("Patient Record Updated Successfully");
                } else {
                    System.out.println("Patient Not Found");
                }
            }

            else if(choice == 5) {
                System.out.print("Enter Patient ID: ");
                int id = sc.nextInt();

                String query = "DELETE FROM patients WHERE patient_id=?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setInt(1, id);

                int result = ps.executeUpdate();

                if(result > 0) {
                    System.out.println("Patient Deleted Successfully");
                } else {
                    System.out.println("Patient Not Found");
                }
            }

            else if(choice == 6) {
                sc.nextLine();

                System.out.print("Enter Doctor Name: ");
                String doctor = sc.nextLine();

                String query = "SELECT * FROM patients WHERE doctor_name=?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setString(1, doctor);

                ResultSet rs = ps.executeQuery();

                while(rs.next()) {
                    System.out.println(rs.getInt("patient_id") + " "
                        + rs.getString("patient_name") + " "
                        + rs.getInt("age") + " "
                        + rs.getString("disease") + " "
                        + rs.getString("doctor_name") + " "
                        + rs.getDouble("consultation_fee"));
                }
            }

            con.close();

        } catch(Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}