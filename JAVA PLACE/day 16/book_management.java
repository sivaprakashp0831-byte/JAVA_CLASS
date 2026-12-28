
import java.util.Scanner;

class Book {
    String bookName;
    String author;

    Book(String bookName, String author) {
        this.bookName = bookName;
        this.author = author;
    }

    void displayBook() {
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
    }
}

class Library extends Book {
    int bookId;
    String studentName;

    Library(int bookId, String studentName,
            String bookName, String author) {

        super(bookName, author);
        this.bookId = bookId;
        this.studentName = studentName;
    }

    void display() {
        System.out.println("\nBook ID: " + bookId);
        System.out.println("Student Name: " + studentName);
        displayBook();
    }
}

public class book_management {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of books: ");
        int n = sc.nextInt();
        sc.nextLine();

        Library books[] = new Library[n];

        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter Book " + (i + 1) + " Details");

            System.out.print("Enter Book ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Student Name: ");
            String student = sc.nextLine();

            System.out.print("Enter Book Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Author Name: ");
            String author = sc.nextLine();

            books[i] = new Library(id, student, name, author);
        }

        System.out.println("\n===== LIBRARY DETAILS =====");

        for (int i = 0; i < n; i++) {
            books[i].display();
        }

        sc.close();
    }
}

