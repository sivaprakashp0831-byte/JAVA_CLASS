
import java.util.Scanner;

class BooksNotAvailableException extends Exception {

    BooksNotAvailableException(String message) {
        super(message);
    }
}

public class Library {

    int availableBooks = 30;

    void borrowBooks(int requiredBooks)
            throws BooksNotAvailableException {

        if (requiredBooks <= 0) {
            throw new IllegalArgumentException(
                "Enter a valid book quantity"
            );
        }

        if (requiredBooks > availableBooks) {
            throw new BooksNotAvailableException(
                "Required books are not available!"
            );
        }

        availableBooks = availableBooks - requiredBooks;

        System.out.println("Books borrowed successfully!");
        System.out.println("Remaining books: " + availableBooks);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Library library = new Library();

        try {
            System.out.print("Enter number of books required: ");
            int requiredBooks = sc.nextInt();

            library.borrowBooks(requiredBooks);
        }
        catch (BooksNotAvailableException e) {
            System.out.println(e.getMessage());
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        catch (java.util.InputMismatchException e) {
            System.out.println("Please enter a number!");
        }

        sc.close();
    }
}
