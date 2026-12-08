package JdbcOopsCollections.Task19;

import java.sql.*;
import java.util.ArrayList;

public class BookDAO {

    public ArrayList<Book> getAllBooks() throws Exception {
        ArrayList<Book> books = new ArrayList<>();

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement("SELECT * FROM books");
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            books.add(new Book(
                rs.getInt("book_id"),
                rs.getString("book_name"),
                rs.getString("author"),
                rs.getDouble("price"),
                rs.getInt("available_copies")
            ));
        }

        con.close();
        return books;
    }

    public boolean insertBook(Book b) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO books(book_name, author, price, available_copies) VALUES(?,?,?,?)"
        );

        ps.setString(1, b.getBookName());
        ps.setString(2, b.getAuthor());
        ps.setDouble(3, b.getPrice());
        ps.setInt(4, b.getAvailableCopies());

        int result = ps.executeUpdate();
        con.close();

        return result > 0;
    }

    public boolean updateAvailability(int id, int copies) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "UPDATE books SET available_copies=? WHERE book_id=?"
        );

        ps.setInt(1, copies);
        ps.setInt(2, id);

        int result = ps.executeUpdate();
        con.close();

        return result > 0;
    }

    public boolean deleteBook(int id) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "DELETE FROM books WHERE book_id=?"
        );

        ps.setInt(1, id);

        int result = ps.executeUpdate();
        con.close();

        return result > 0;
    }
}
