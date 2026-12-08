package JdbcOopsCollections.Task19;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        LibraryService service = new LibraryService();

        System.out.println("1. Display All Books");
        System.out.println("2. Display Unique Authors");
        System.out.println("3. Search Book by ID");
        System.out.println("4. Insert New Book");
        System.out.println("5. Update Book Availability");
        System.out.println("6. Delete Book");
        System.out.println("7. Display Books by Author");

        System.out.print("Enter Choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {
            case 1:
                service.displayBooks();
                break;

            case 2:
                service.displayAuthors();
                break;

            case 3:
                System.out.print("Enter Book ID: ");
                int id = sc.nextInt();
                service.searchBook(id);
                break;

            case 4:
                System.out.print("Enter Book Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Author: ");
                String author = sc.nextLine();

                System.out.print("Enter Price: ");
                double price = sc.nextDouble();

                System.out.print("Enter Available Copies: ");
                int copies = sc.nextInt();

                service.insertBook(new Book(name, author, price, copies));
                break;

            case 5:
                System.out.print("Enter Book ID: ");
                id = sc.nextInt();

                System.out.print("Enter Available Copies: ");
                copies = sc.nextInt();

                service.updateAvailability(id, copies);
                break;

            case 6:
                System.out.print("Enter Book ID: ");
                id = sc.nextInt();
                service.deleteBook(id);
                break;

            case 7:
                System.out.print("Enter Author Name: ");
                author = sc.nextLine();
                service.displayByAuthor(author);
                break;

            default:
                System.out.println("Invalid Choice");
        }

        sc.close();
    }
}
