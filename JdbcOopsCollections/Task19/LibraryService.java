package JdbcOopsCollections.Task19;

import java.util.*;

public class LibraryService {
    private ArrayList<Book> books;
    private HashSet<String> authors;
    private HashMap<Integer, Book> bookMap;
    private BookDAO dao;

    public LibraryService() throws Exception {
        dao = new BookDAO();
        refreshBooks();
    }

    public void refreshBooks() throws Exception {
        books = dao.getAllBooks();
        authors = new HashSet<>();
        bookMap = new HashMap<>();

        for (Book b : books) {
            authors.add(b.getAuthor());
            bookMap.put(b.getBookId(), b);
        }
    }

    public void displayBooks() {
        for (Book b : books) {
            b.display();
            System.out.println();
        }
    }

    public void displayAuthors() {
        for (String author : authors) {
            System.out.println(author);
        }
    }

    public void searchBook(int id) {
        if (bookMap.containsKey(id)) {
            bookMap.get(id).display();
        } else {
            System.out.println("Book Not Found");
        }
    }

    public void insertBook(Book b) throws Exception {
        if (dao.insertBook(b)) {
            refreshBooks();
            System.out.println("Book Inserted Successfully");
        }
    }

    public void updateAvailability(int id, int copies) throws Exception {
        if (copies < 0) {
            System.out.println("Invalid Copies");
            return;
        }

        if (dao.updateAvailability(id, copies)) {
            refreshBooks();
            System.out.println("Availability Updated Successfully");
        } else {
            System.out.println("Book Not Found");
        }
    }

    public void deleteBook(int id) throws Exception {
        if (dao.deleteBook(id)) {
            refreshBooks();
            System.out.println("Book Deleted Successfully");
        } else {
            System.out.println("Book Not Found");
        }
    }

    public void displayByAuthor(String author) {
        boolean found = false;

        for (Book b : books) {
            if (b.getAuthor().equalsIgnoreCase(author)) {
                b.display();
                System.out.println();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Books Found for This Author");
        }
    }
}
