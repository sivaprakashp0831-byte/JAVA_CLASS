
import java.util.Scanner;
public class guess {
    static Scanner sc = new Scanner(System.in);
    static String secretWord = "JAVA";
    //  Method 1
    static void displayWelcome() {
        System.out.println("Welcome Guessing Word");
        System.out.println("Guess the secret word");
        System.out.println("You have 3 attempts");
    }
    // Method 2
    static boolean checkGuess(String guess) {
        return guess.equalsIgnoreCase(secretWord);
    }
    // Method 3
    static void displayHint(int attempt) {
        if (attempt == 1) {
            System.out.println("Hint 1 : It is a programming language");
        } else if (attempt == 2) {
            System.out.println("Hint 2 : It has 4 letters");
        } else if (attempt == 3) {
            System.out.println("Hint 3 : First letter starts with J");
        }
    }
    // Method 4
    static void startGame() {
        int attempts = 3;
        boolean won = false;
        for (int i = 1; i <= attempts; i++) {
            displayHint(i);
            System.out.println("Enter your guess: ");
            String guess = sc.nextLine();

            if (checkGuess(guess)) {
                System.out.println("You Won!");
                won = true;
                break;
            } else {
                System.out.println("Wrong guess");
                System.out.println("Attempts left : " + (attempts - i));
            }
        }

        if (!won) {
            System.out.println("Game Over! The secret word was " + secretWord);
        }
    }

    // Main method to run the program
    public static void main(String[] args) {
        displayWelcome();
        startGame();
    }
}
