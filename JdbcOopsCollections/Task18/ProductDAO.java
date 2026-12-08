package JdbcOopsCollections.Task18;

import java.sql.*;
import java.util.HashMap;

public class ProductDAO {

    public HashMap<Integer, Product> getAllProducts() throws Exception {
        HashMap<Integer, Product> products = new HashMap<>();

        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM products");

        while(rs.next()) {
            Product p = new Product(
                rs.getInt("product_id"),
                rs.getString("product_name"),
                rs.getString("category"),
                rs.getDouble("price"),
                rs.getInt("quantity")
            );

            products.put(p.getProductId(), p);
        }

        con.close();
        return products;
    }

    public void updateQuantity(int id, int quantity) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "UPDATE products SET quantity=? WHERE product_id=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, quantity);
        ps.setInt(2, id);

        int result = ps.executeUpdate();

        if(result > 0)
            System.out.println("Product Quantity Updated Successfully");
        else
            System.out.println("Product Not Found");

        con.close();
    }
}