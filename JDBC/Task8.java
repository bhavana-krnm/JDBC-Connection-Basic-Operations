import java.sql.*;
import java.util.Scanner;

public class Task8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/bank_db";
        String user = "root";
        String password = "mysql@123Karanam";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            System.out.println("1. Create New Account");
            System.out.println("2. Display Account Details");
            System.out.println("3. Search Account by Number");
            System.out.println("4. Deposit Money");
            System.out.println("5. Withdraw Money");
            System.out.println("6. Update Account Balance");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            if(choice == 1) {
                sc.nextLine();
                System.out.print("Enter Account Holder Name: ");
                String name = sc.nextLine();
                System.out.print("Enter Account Number: ");
                String number = sc.nextLine();
                System.out.print("Enter Initial Balance: ");
                double balance = sc.nextDouble();

                String query = "INSERT INTO accounts(account_holder,account_number,balance) VALUES(?,?,?)";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setString(1, name);
                ps.setString(2, number);
                ps.setDouble(3, balance);

                int result = ps.executeUpdate();
                if(result > 0) System.out.println("Account Created Successfully");

            } else if(choice == 2) {
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM accounts");

                while(rs.next()) {
                    System.out.println(rs.getInt("account_id") + " "
                        + rs.getString("account_holder") + " "
                        + rs.getString("account_number") + " "
                        + rs.getDouble("balance"));
                }

            } else if(choice == 3) {
                sc.nextLine();
                System.out.print("Enter Account Number: ");
                String number = sc.nextLine();

                String query = "SELECT * FROM accounts WHERE account_number=?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setString(1, number);
                ResultSet rs = ps.executeQuery();

                if(rs.next()) {
                    System.out.println(rs.getInt("account_id") + " "
                        + rs.getString("account_holder") + " "
                        + rs.getString("account_number") + " "
                        + rs.getDouble("balance"));
                } else {
                    System.out.println("Account Not Found");
                }

            } else if(choice == 4) {
                sc.nextLine();
                System.out.print("Enter Account Number: ");
                String number = sc.nextLine();
                System.out.print("Enter Deposit Amount: ");
                double amount = sc.nextDouble();

                String query = "UPDATE accounts SET balance=balance+? WHERE account_number=?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setDouble(1, amount);
                ps.setString(2, number);

                int result = ps.executeUpdate();
                if(result > 0) System.out.println("Money Deposited Successfully");
                else System.out.println("Account Not Found");

            } else if(choice == 5) {
                sc.nextLine();
                System.out.print("Enter Account Number: ");
                String number = sc.nextLine();
                System.out.print("Enter Withdrawal Amount: ");
                double amount = sc.nextDouble();

                String query = "UPDATE accounts SET balance=balance-? WHERE account_number=? AND balance>=?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setDouble(1, amount);
                ps.setString(2, number);
                ps.setDouble(3, amount);

                int result = ps.executeUpdate();
                if(result > 0) {
                    System.out.println("Money Withdrawn Successfully");
                } else {
                    System.out.println("Account Not Found or Insufficient Balance");
                }

            } else if(choice == 6) {
                sc.nextLine();
                System.out.print("Enter Account Number: ");
                String number = sc.nextLine();
                System.out.print("Enter New Balance: ");
                double balance = sc.nextDouble();

                String query = "UPDATE accounts SET balance=? WHERE account_number=?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setDouble(1, balance);
                ps.setString(2, number);

                int result = ps.executeUpdate();
                if(result > 0) System.out.println("Account Balance Updated Successfully");
                else System.out.println("Account Not Found");
            }

            con.close();
        } catch(Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}