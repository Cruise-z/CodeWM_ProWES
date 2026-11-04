/**
 * Game class manages the overall game flow, including player interactions and rule enforcement.
 * It coordinates between players and the rules engine to ensure proper game execution.
 */
public class Game {
    /** First player in the game. */
    private final Player player1;
    
    /** Second player in the game. */
    private final Player player2;
    
    /** Rules engine that defines valid moves and win conditions. */
    private final Rules rules;

    /**
     * Constructor initializes the game with two players and the rules engine.
     */
    public Game() {
        this.player1 = new Player('X');
        this.player2 = new Player('O');
        this.rules = new Rules();
    }

    /**
     * Starts the game by initializing the game board and beginning the turn sequence.
     * This method orchestrates the core game loop until the game ends.
     */
    public void startGame() {
        // Initialize game board (empty state)
        char[][] board = new char[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }

        boolean gameEnded = false;
        Player currentPlayer = player1;

        // Game loop
        while (!gameEnded) {
            // Display current board state
            displayBoard(board);

            // Get move from current player
            int[] move = currentPlayer.makeMove(board);
            
            // Validate move
            if (!rules.isValidMove(board, move[0], move[1])) {
                System.out.println("Invalid move! Try again.");
                continue;
            }

            // Apply move to board
            board[move[0]][move[1]] = currentPlayer.getSymbol();

            // Check win condition
            if (rules.checkWinCondition(board, currentPlayer.getSymbol())) {
                displayBoard(board);
                System.out.println("Player " + currentPlayer.getSymbol() + " wins!");
                gameEnded = true;
                break;
            }

            // Check for draw
            if (isBoardFull(board)) {
                displayBoard(board);
                System.out.println("It's a draw!");
                gameEnded = true;
                break;
            }

            // Switch player
            currentPlayer = (currentPlayer == player1) ? player2 : player1;
        }
    }

    /**
     * Ends the game and performs any necessary cleanup.
     * Currently does nothing but can be extended for future enhancements.
     */
    public void endGame() {
        // Cleanup operations can be added here if needed
        System.out.println("Game ended.");
    }

    /**
     * Displays the current state of the game board.
     *
     * @param board the 3x3 game board to display
     */
    private void displayBoard(char[][] board) {
        System.out.println("\nCurrent board:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(" " + board[i][j] + " ");
                if (j < 2) System.out.print("|");
            }
            System.out.println();
            if (i < 2) System.out.println("-----------");
        }
        System.out.println();
    }

    /**
     * Checks if the game board is completely filled with moves.
     *
     * @param board the 3x3 game board to check
     * @return true if board is full, false otherwise
     */
    private boolean isBoardFull(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
}