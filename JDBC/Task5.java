import java.sql.*;
import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/inventory_db";
        String user = "root";
        String password = "mysql@123Karanam";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            System.out.print("Enter Product ID: ");
            int id = sc.nextInt();

            String query = "DELETE FROM products WHERE product_id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            int result = ps.executeUpdate();

            System.out.println("Affected Rows: " + result);

            if(result > 0) {
                System.out.println("Product Deleted Successfully");
            } else {
                System.out.println("Product Not Found");
            }

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM products");

            System.out.println("Remaining Products:");

            while(rs.next()) {
                System.out.println(rs.getInt("product_id") + " "
                    + rs.getString("product_name") + " "
                    + rs.getString("category") + " "
                    + rs.getDouble("price") + " "
                    + rs.getInt("quantity"));
            }

            con.close();
            ps.close();
            st.close();
            rs.close();

        } catch(Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}