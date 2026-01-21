import java.util.Scanner;

/**
 * TicTacToe.java
 * A command-line Tic Tac Toe game for two players.
 * Players take turns placing 'X' or 'O' on a 3x3 grid.
 * The game checks for a winner or draw after each move and allows replay.
 */
public class TicTacToe {
    private static char[][] board = new char[3][3]; // 3x3 game board
    private static char currentPlayer = 'X'; // Start with player X
    private static String playerXName;
    private static String playerOName;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean playAgain = true;

        System.out.println("Welcome to Tic Tac Toe!");
        System.out.println("Players take turns entering row and column (0-2) to place their mark.");
        System.out.println("Player X goes first. Let's play!\n");

        System.out.print("Enter name for Player X: ");
        playerXName = scanner.nextLine();
        System.out.print("Enter name for Player O: ");
        playerOName = scanner.nextLine();

        while (playAgain) {
            initializeBoard();
            boolean gameOver = false;

            while (!gameOver) {
                displayBoard();
                System.out.println(getCurrentPlayerName() + ", enter your move (row col): ");
                int row = -1, col = -1;

                // Input validation loop
                while (true) {
                    try {
                        row = scanner.nextInt();
                        col = scanner.nextInt();
                        if (row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == ' ') {
                            break; // Valid input
                        } else {
                            System.out.println("Invalid move. Please enter row and col (0-2) for an empty cell: ");
                        }
                    } catch (Exception e) {
                        System.out.println("Invalid input. Please enter two integers (row col): ");
                        scanner.nextLine(); // Clear invalid input
                    }
                }

                // Place the mark
                board[row][col] = currentPlayer;

                // Check for winner
                if (checkWinner()) {
                    displayBoard();
                    System.out.println(getCurrentPlayerName() + " wins!");
                    gameOver = true;
                } else if (isDraw()) {
                    displayBoard();
                    System.out.println("It's a draw!");
                    gameOver = true;
                } else {
                    // Switch player
                    currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
                }
            }

            // Ask to play again
            System.out.println("Do you want to play again? (y/n): ");
            String response = scanner.next();
            playAgain = response.equalsIgnoreCase("y");
        }

        System.out.println("Thanks for playing!");
        scanner.close();
    }

    /**
     * Initializes the board with empty spaces.
     */
    private static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
    }

    /**
     * Displays the current state of the board.
     */
    private static void displayBoard() {
        System.out.println("  0   1   2");
        for (int i = 0; i < 3; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j]);
                if (j < 2) System.out.print(" | ");
            }
            System.out.println();
            if (i < 2) System.out.println("  -----------");
        }
        System.out.println();
    }

    /**
     * Checks if the current player has won.
     * @return true if current player wins, false otherwise
     */
    private static boolean checkWinner() {
        // Check rows and columns
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == currentPlayer && board[i][1] == currentPlayer && board[i][2] == currentPlayer) ||
                (board[0][i] == currentPlayer && board[1][i] == currentPlayer && board[2][i] == currentPlayer)) {
                return true;
            }
        }
        // Check diagonals
        if ((board[0][0] == currentPlayer && board[1][1] == currentPlayer && board[2][2] == currentPlayer) ||
            (board[0][2] == currentPlayer && board[1][1] == currentPlayer && board[2][0] == currentPlayer)) {
            return true;
        }
        return false;
    }

    /**
     * Checks if the game is a draw (no empty cells left).
     * @return true if draw, false otherwise
     */
    private static boolean isDraw() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Gets the name of the current player.
     * @return the name of the current player
     */
    private static String getCurrentPlayerName() {
        return currentPlayer == 'X' ? playerXName : playerOName;
    }
}
