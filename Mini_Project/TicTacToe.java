
import java.util.Scanner;
import java.util.Random;

class TicTacToe {

    static char[][] board = {
        {'0', '1', '2'},
        {'3', '4', '5'},
        {'6', '7', '8'}
    };

    // Display board
    static void displayBoard() {

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print(board[i][j] + " ");

            }

            System.out.println();
        }
    }

    // Check winner
    static boolean checkWinner(char mark) {

        // Check rows and columns
        for (int i = 0; i < 3; i++) {

            if (board[i][0] == mark &&
                board[i][1] == mark &&
                board[i][2] == mark) {
                return true;
            }

            if (board[0][i] == mark &&
                board[1][i] == mark &&
                board[2][i] == mark) {
                return true;
            }
        }

        // Check diagonals
        if (board[0][0] == mark &&
            board[1][1] == mark &&
            board[2][2] == mark) {
            return true;
        }

        if (board[0][2] == mark &&
            board[1][1] == mark &&
            board[2][0] == mark) {
            return true;
        }

        return false;
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int position;
        int computerPosition;

        while (true) {

            displayBoard();

            // User turn
            System.out.print("Enter X position (0-8): ");
            position = sc.nextInt();

            int row = position / 3;
            int col = position % 3;

            // Check valid and empty position
            if (position < 0 || position > 8 ||
                board[row][col] == 'X' ||
                board[row][col] == 'O') {

                System.out.println("Invalid or occupied position!");
                continue;
            }

            board[row][col] = 'X';

            if (checkWinner('X')) {
                displayBoard();
                System.out.println("Winner is X!");
                break;
            }

            // Computer turn
            while (true) {

                computerPosition = random.nextInt(9);

                int computerRow = computerPosition / 3;
                int computerCol = computerPosition % 3;

                if (board[computerRow][computerCol] != 'X' &&
                    board[computerRow][computerCol] != 'O') {

                    board[computerRow][computerCol] = 'O';
                    break;
                }
            }

            System.out.println("Computer selected: " + computerPosition);

            if (checkWinner('O')) {
                displayBoard();
                System.out.println("Winner is O!");
                break;
            }

            // Check draw
            boolean empty = false;

            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {

                    if (board[i][j] != 'X' &&
                        board[i][j] != 'O') {
                        empty = true;
                    }
                }
            }

            if (!empty) {
                displayBoard();
                System.out.println("Match Draw!");
                break;
            }
        }

        sc.close();
    }
}

