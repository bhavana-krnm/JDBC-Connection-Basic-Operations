package JdbcOopsCollections.Task19;

import java.sql.*;

public class DBConnection {
    public static Connection getConnection() throws Exception {
        String url = "jdbc:mysql://localhost:3306/library_db";
        String user = "root";
        String password = "mysql@123Karanam";

        return DriverManager.getConnection(url, user, password);
    }
}
