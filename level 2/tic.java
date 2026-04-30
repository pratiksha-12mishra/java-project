import java.util.*;
public class tic{
// devlop a two player console tic-tac-toe game
 static char[][] board = new char[3][3];
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char currentPlayer = 'X';

        initializeBoard();
          while (true) {
            printBoard();

            System.out.print("Player " + currentPlayer + " enter row: ");
            int row = sc.nextInt()-1;

            System.out.print("Player " + currentPlayer + " enter column: ");
            int col = sc.nextInt()-1;
            if (!isValidMove(row, col)) {
                System.out.println("Invalid move! Try again.\n");
                continue;
            }

            makeMove(row, col, currentPlayer);

            if (checkWinner(currentPlayer)) {
                printBoard();
                System.out.println(" Player " + currentPlayer + " wins!");
                break;
            }

            if (isDraw()) {
                printBoard();
                System.out.println(" It's a draw!");
                break;
            }

            currentPlayer = switchPlayer(currentPlayer);
        }

        sc.close();
    }

    // Initialize board
    static void initializeBoard() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                board[i][j] = ' ';
    }

    // Print board
    static void printBoard() {
        System.out.println();
        for (int i = 0; i < 3; i++) {
            System.out.println(" " + board[i][0] + " | " + board[i][1] + " | " + board[i][2]);
            if (i < 2) System.out.println("---+---+---");
        }
        System.out.println();
    }

    // Check if move is valid
    static boolean isValidMove(int row, int col) {
        return row >= 0 && row < 3 &&
               col >= 0 && col < 3 &&
               board[row][col] == ' ';
    }

    // Place move
    static void makeMove(int row, int col, char player) {
        board[row][col] = player;
    }

    // Switch player
    static char switchPlayer(char player) {
        return (player == 'X') ? 'O' : 'X';
    }

    // Check winner
    static boolean checkWinner(char p) {
        // Rows & columns
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == p && board[i][1] == p && board[i][2] == p) ||
                (board[0][i] == p && board[1][i] == p && board[2][i] == p)) {
                return true;
            }
        }

        // Diagonals
        if ((board[0][0] == p && board[1][1] == p && board[2][2] == p) ||
            (board[0][2] == p && board[1][1] == p && board[2][0] == p)) {
            return true;
        }

        return false;
    }

    // Check draw
    static boolean isDraw() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j] == ' ')
                    return false;

        return true;
    }
}

