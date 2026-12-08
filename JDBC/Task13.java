import java.sql.*;
import java.util.Scanner;

public class Task13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/inventory_db";
        String user = "root";
        String password = "mysql@123Karanam";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            System.out.println("1. Display Products with Quantity Below 10");
            System.out.println("2. Calculate Total Inventory Value");
            System.out.println("3. Display Products by Category");
            System.out.println("4. Find Most Expensive Product");
            System.out.println("5. Display Products Sorted by Price");
            System.out.println("6. Update Stock Quantity");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            if(choice == 1) {
                String query = "SELECT * FROM products WHERE quantity<10";
                PreparedStatement ps = con.prepareStatement(query);
                ResultSet rs = ps.executeQuery();

                while(rs.next()) {
                    System.out.println(rs.getInt("product_id") + " "
                        + rs.getString("product_name") + " "
                        + rs.getString("category") + " "
                        + rs.getDouble("price") + " "
                        + rs.getInt("quantity"));
                }

            } else if(choice == 2) {
                String query = "SELECT SUM(price*quantity) FROM products";
                PreparedStatement ps = con.prepareStatement(query);
                ResultSet rs = ps.executeQuery();

                if(rs.next())
                    System.out.println("Total Inventory Value: " + rs.getDouble(1));

            } else if(choice == 3) {
                sc.nextLine();
                System.out.print("Enter Category: ");
                String category = sc.nextLine();

                String query = "SELECT * FROM products WHERE category=?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setString(1, category);
                ResultSet rs = ps.executeQuery();

                while(rs.next()) {
                    System.out.println(rs.getInt("product_id") + " "
                        + rs.getString("product_name") + " "
                        + rs.getString("category") + " "
                        + rs.getDouble("price") + " "
                        + rs.getInt("quantity"));
                }

            } else if(choice == 4) {
                String query = "SELECT * FROM products ORDER BY price DESC LIMIT 1";
                PreparedStatement ps = con.prepareStatement(query);
                ResultSet rs = ps.executeQuery();

                if(rs.next()) {
                    System.out.println(rs.getInt("product_id") + " "
                        + rs.getString("product_name") + " "
                        + rs.getDouble("price"));
                }

            } else if(choice == 5) {
                String query = "SELECT * FROM products ORDER BY price";
                PreparedStatement ps = con.prepareStatement(query);
                ResultSet rs = ps.executeQuery();

                while(rs.next()) {
                    System.out.println(rs.getInt("product_id") + " "
                        + rs.getString("product_name") + " "
                        + rs.getDouble("price") + " "
                        + rs.getInt("quantity"));
                }

            } else if(choice == 6) {
                System.out.print("Enter Product ID: ");
                int id = sc.nextInt();
                System.out.print("Enter New Stock Quantity: ");
                int quantity = sc.nextInt();

                String query = "UPDATE products SET quantity=quantity+? WHERE product_id=?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setInt(1, quantity);
                ps.setInt(2, id);

                int result = ps.executeUpdate();
                if(result > 0)
                    System.out.println("Stock Updated Successfully");
                else
                    System.out.println("Product Not Found");
            }

            con.close();
        } catch(Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}