
import java.util.*;

public class LibraryManagement {

    // Book model
    static class Book {
        private int id;
        private String title;
        private String author;
        private boolean issued;

        public Book(int id, String title, String author) {
            this.id = id;
            this.title = title;
            this.author = author;
            this.issued = false;
        }

        public int getId() {
            return id;
        }

        public String getTitle() {
            return title;
        }

        public boolean isIssued() {
            return issued;
        }

        public void issue() {
            issued = true;
        }

        public void returnBook() {
            issued = false;
        }

        @Override
        public String toString() {
            return "ID: " + id
                    + " | Title: " + title
                    + " | Author: " + author
                    + " | Status: " + (issued ? "Issued" : "Available");
        }
    }


    // Service class
    static class LibraryService {

        private Map<Integer, Book> books = new HashMap<>();

        // Flow 1: Add book
        public void addBook(Book book) {

            if (book == null) {
                System.out.println("Invalid book!");
                return;
            }

            if (book.getId() <= 0) {
                System.out.println("Book ID must be positive!");
                return;
            }

            if (books.containsKey(book.getId())) {
                System.out.println("Book ID already exists!");
                return;
            }

            books.put(book.getId(), book);

            System.out.println("Book added successfully!");
        }


        // View all books
        public void viewBooks() {

            if (books.isEmpty()) {
                System.out.println("No books available.");
                return;
            }

            System.out.println("\nBOOK CATALOGUE");

            for (Book book : books.values()) {
                System.out.println(book);
            }
        }


        // Flow 2: Issue book
        public void issueBook(int id) {

            Book book = books.get(id);

            if (book == null) {
                System.out.println("Book not found!");
                return;
            }

            if (book.isIssued()) {
                System.out.println("Book is already issued!");
                return;
            }

            book.issue();

            System.out.println(
                    "Book issued successfully: " + book.getTitle()
            );
        }


        // Return book
        public void returnBook(int id) {

            Book book = books.get(id);

            if (book == null) {
                System.out.println("Book not found!");
                return;
            }

            if (!book.isIssued()) {
                System.out.println("Book was not issued!");
                return;
            }

            book.returnBook();

            System.out.println(
                    "Book returned successfully: " + book.getTitle()
            );
        }
    }


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        LibraryService library = new LibraryService();

        // Sample books
        library.addBook(
                new Book(101, "Java Programming", "James Gosling")
        );

        library.addBook(
                new Book(102, "Python Basics", "Guido van Rossum")
        );

        library.addBook(
                new Book(103, "Data Structures", "Mark Allen Weiss")
        );


        int choice;

        do {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Enter a valid number!");
                scanner.next();
                System.out.print("Enter your choice: ");
            }

            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Book Title: ");
                    String title = scanner.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = scanner.nextLine();

                    library.addBook(
                            new Book(id, title, author)
                    );
                    break;


                case 2:
                    library.viewBooks();
                    break;


                case 3:
                    System.out.print("Enter Book ID to issue: ");
                    int issueId = scanner.nextInt();

                    library.issueBook(issueId);
                    break;


                case 4:
                    System.out.print("Enter Book ID to return: ");
                    int returnId = scanner.nextInt();

                    library.returnBook(returnId);
                    break;


                case 5:
                    System.out.println("Thank you for using the system!");
                    break;


                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        scanner.close();
    }
}

