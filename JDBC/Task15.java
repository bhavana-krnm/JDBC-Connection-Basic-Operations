import java.sql.*;
import java.util.Scanner;

public class Task15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/bank_db";
        String user = "root";
        String password = "mysql@123Karanam";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            System.out.print("Enter Sender Account Number: ");
            String sender = sc.nextLine();

            System.out.print("Enter Receiver Account Number: ");
            String receiver = sc.nextLine();

            System.out.print("Enter Transfer Amount: ");
            double amount = sc.nextDouble();

            if(amount <= 0) {
                System.out.println("Invalid Transfer Amount");
                con.close();
                sc.close();
                return;
            }

            con.setAutoCommit(false);

            try {
                String check = "SELECT balance FROM accounts WHERE account_number IN (?,?)";
                PreparedStatement ps1 = con.prepareStatement(check);
                ps1.setString(1, sender);
                ps1.setString(2, receiver);
                ResultSet rs = ps1.executeQuery();

                int count = 0;
                double senderBalance = 0;

                while(rs.next()) {
                    count++;
                    if(count == 1)
                        senderBalance = rs.getDouble("balance");
                }

                if(count != 2) {
                    throw new SQLException("Sender or Receiver Account Not Found");
                }

                if(senderBalance < amount) {
                    throw new SQLException("Insufficient Balance");
                }

                String deduct = "UPDATE accounts SET balance=balance-? WHERE account_number=? AND balance>=?";
                PreparedStatement ps2 = con.prepareStatement(deduct);
                ps2.setDouble(1, amount);
                ps2.setString(2, sender);
                ps2.setDouble(3, amount);

                if(ps2.executeUpdate() != 1) {
                    throw new SQLException("Money Deduction Failed");
                }

                String add = "UPDATE accounts SET balance=balance+? WHERE account_number=?";
                PreparedStatement ps3 = con.prepareStatement(add);
                ps3.setDouble(1, amount);
                ps3.setString(2, receiver);

                if(ps3.executeUpdate() != 1) {
                    throw new SQLException("Money Transfer Failed");
                }

                con.commit();
                System.out.println("Money Transferred Successfully");

            } catch(Exception e) {
                con.rollback();
                System.out.println("Transaction Failed: " + e.getMessage());
                System.out.println("Transaction Rolled Back");
            }

            con.setAutoCommit(true);
            con.close();

        } catch(Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}