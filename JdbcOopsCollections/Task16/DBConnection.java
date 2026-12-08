package JdbcOopsCollections.Task16;

import java.sql.*;

public class DBConnection {
    public static Connection getConnection() throws Exception {
        String url = "jdbc:mysql://localhost:3306/company_db";
        String user = "root";
        String password = "mysql@123Karanam";

        return DriverManager.getConnection(url, user, password);
    }
}