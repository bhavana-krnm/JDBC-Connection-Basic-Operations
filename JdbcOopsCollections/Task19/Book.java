package JdbcOopsCollections.Task19;

public class Book {
    private int bookId;
    private String bookName;
    private String author;
    private double price;
    private int availableCopies;

    public Book(int bookId, String bookName, String author, double price, int availableCopies) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = price;
        this.availableCopies = availableCopies;
    }

    public Book(String bookName, String author, double price, int availableCopies) {
        this.bookName = bookName;
        this.author = author;
        this.price = price;
        this.availableCopies = availableCopies;
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public String getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public void setAvailableCopies(int availableCopies) {
        this.availableCopies = availableCopies;
    }

    public void display() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("Available Copies: " + availableCopies);
    }
}
