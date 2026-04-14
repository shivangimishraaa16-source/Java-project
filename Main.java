import java.util.Scanner;

// Book Class
class Book {
    private String title;
    private String author;
    private boolean isAvailable;

    // Constructor
    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void issueBook() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println("✅ Book issued successfully");
        } else {
            System.out.println("❌ Book is already issued");
        }
    }

    public void returnBook() {
        if (!isAvailable) {
            isAvailable = true;
            System.out.println("✅ Book returned successfully");
        } else {
            System.out.println("❌ Book was not issued");
        }
    }

    public void display() {
        System.out.println(title + " by " + author + " - " +
                (isAvailable ? "Available" : "Issued"));
    }
}

// Library Class
class Library {
    private Book[] books;

    // Constructor
    public Library() {
        books = new Book[5];

        books[0] = new Book("Java Basics", "James Gosling");
        books[1] = new Book("Data Structures", "Mark Allen");
        books[2] = new Book("OOP Concepts", "Bjarne Stroustrup");
        books[3] = new Book("Algorithms", "CLRS");
        books[4] = new Book("Operating Systems", "Galvin");
    }

    // Display all books
    public void displayBooks() {
        System.out.println("\n📚 Book List:");
        for (Book book : books) {
            book.display();
        }
    }

    // Search book
    public Book searchBook(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null;
    }

    // Issue book
    public void issueBook(String title) {
        Book book = searchBook(title);

        if (book != null) {
            book.issueBook();
        } else {
            System.out.println("❌ Book not found");
        }
    }

    // Return book
    public void returnBook(String title) {
        Book book = searchBook(title);

        if (book != null) {
            book.returnBook();
        } else {
            System.out.println("❌ Book not found");
        }
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();
        int choice;

        do {
            System.out.println("\n====== 📖 Library Menu ======");
            System.out.println("1. Display Books");
            System.out.println("2. Search Book");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {

                case 1:
                    library.displayBooks();
                    break;

                case 2:
                    System.out.print("Enter book title: ");
                    String search = sc.nextLine();
                    Book found = library.searchBook(search);

                    if (found != null) {
                        found.display();
                    } else {
                        System.out.println("❌ Book not found");
                    }
                    break;

                case 3:
                    System.out.print("Enter book title to issue: ");
                    String issue = sc.nextLine();
                    library.issueBook(issue);
                    break;

                case 4:
                    System.out.print("Enter book title to return: ");
                    String ret = sc.nextLine();
                    library.returnBook(ret);
                    break;

                case 5:
                    System.out.println("👋 Exiting...");
                    break;

                default:
                    System.out.println("❌ Invalid choice");
            }

        } while (choice != 5);

        sc.close();
    }
}