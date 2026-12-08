import java.sql.*;
import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/library_db";
        String user = "root";
        String password = "mysql@123Karanam";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            System.out.println("1. Insert Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book by ID");
            System.out.println("4. Update Book");
            System.out.println("5. Delete Book");
            System.out.println("6. Display Available Books");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            if(choice == 1) {
                System.out.print("Enter Book Name: ");
                String name = sc.next();

                System.out.print("Enter Author: ");
                String author = sc.next();

                System.out.print("Enter Price: ");
                double price = sc.nextDouble();

                System.out.print("Enter Available Copies: ");
                int copies = sc.nextInt();

                String query = "INSERT INTO books(book_name,author,price,available_copies) VALUES(?,?,?,?)";
                PreparedStatement ps = con.prepareStatement(query);

                ps.setString(1, name);
                ps.setString(2, author);
                ps.setDouble(3, price);
                ps.setInt(4, copies);

                int result = ps.executeUpdate();

                if(result > 0) {
                    System.out.println("Book Inserted Successfully");
                }
            }

            else if(choice == 2 || choice == 6) {
                String query;

                if(choice == 2) {
                    query = "SELECT * FROM books";
                } else {
                    query = "SELECT * FROM books WHERE available_copies > 0";
                }

                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(query);

                while(rs.next()) {
                    System.out.println(rs.getInt("book_id") + " "
                        + rs.getString("book_name") + " "
                        + rs.getString("author") + " "
                        + rs.getDouble("price") + " "
                        + rs.getInt("available_copies"));
                }
            }

            else if(choice == 3) {
                System.out.print("Enter Book ID: ");
                int id = sc.nextInt();

                String query = "SELECT * FROM books WHERE book_id=?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setInt(1, id);

                ResultSet rs = ps.executeQuery();

                if(rs.next()) {
                    System.out.println(rs.getInt("book_id") + " "
                        + rs.getString("book_name") + " "
                        + rs.getString("author") + " "
                        + rs.getDouble("price") + " "
                        + rs.getInt("available_copies"));
                } else {
                    System.out.println("Book Not Found");
                }
            }

            else if(choice == 4) {
                System.out.print("Enter Book ID: ");
                int id = sc.nextInt();

                System.out.print("Enter New Price: ");
                double price = sc.nextDouble();

                System.out.print("Enter Available Copies: ");
                int copies = sc.nextInt();

                String query = "UPDATE books SET price=?, available_copies=? WHERE book_id=?";
                PreparedStatement ps = con.prepareStatement(query);

                ps.setDouble(1, price);
                ps.setInt(2, copies);
                ps.setInt(3, id);

                int result = ps.executeUpdate();

                if(result > 0) {
                    System.out.println("Book Updated Successfully");
                } else {
                    System.out.println("Book Not Found");
                }
            }

            else if(choice == 5) {
                System.out.print("Enter Book ID: ");
                int id = sc.nextInt();

                String query = "DELETE FROM books WHERE book_id=?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setInt(1, id);

                int result = ps.executeUpdate();

                if(result > 0) {
                    System.out.println("Book Deleted Successfully");
                } else {
                    System.out.println("Book Not Found");
                }
            }

            con.close();

        } catch(Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}