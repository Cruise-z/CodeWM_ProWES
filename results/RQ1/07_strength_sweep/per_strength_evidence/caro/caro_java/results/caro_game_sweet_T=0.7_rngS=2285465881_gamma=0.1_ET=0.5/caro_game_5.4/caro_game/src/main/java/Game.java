/**
 * Game class manages the overall game state and flow.
 * It coordinates between players and enforces game rules.
 */
public class Game {
    
    /** The first player in the game. */
    private final Player player1;
    
    /** The second player in the game. */
    private final Player player2;
    
    /** The rules manager that defines valid moves and win conditions. */
    private final Rules rules;
    
    /**
     * Default constructor initializes the game with two players and rules.
     */
    public Game() {
        this.player1 = new Player('X');
        this.player2 = new Player('O');
        this.rules = new Rules();
    }
    
    /**
     * Starts the game by initializing the game board and beginning the game loop.
     * This method handles the main game flow including player turns and win checking.
     */
    public void startGame() {
        // Initialize game board (assuming a 3x3 board for simplicity)
        char[][] board = new char[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
        
        boolean gameOver = false;
        Player currentPlayer = player1;
        
        // Game loop
        while (!gameOver) {
            // Display current board state
            displayBoard(board);
            
            // Get move from current player
            int[] move = currentPlayer.makeMove(board);
            
            // Validate move
            if (rules.isValidMove(board, move[0], move[1])) {
                // Update board with player's move
                board[move[0]][move[1]] = currentPlayer.getSymbol();
                
                // Check for win condition
                if (rules.checkWinCondition(board, currentPlayer.getSymbol())) {
                    displayBoard(board);
                    System.out.println("Player " + currentPlayer.getSymbol() + " wins!");
                    gameOver = true;
                } else if (isBoardFull(board)) {
                    // Check for draw
                    displayBoard(board);
                    System.out.println("It's a draw!");
                    gameOver = true;
                } else {
                    // Switch to other player
                    currentPlayer = (currentPlayer == player1) ? player2 : player1;
                }
            } else {
                System.out.println("Invalid move! Try again.");
            }
        }
        
        endGame();
    }
    
    /**
     * Ends the game and performs any necessary cleanup.
     */
    public void endGame() {
        System.out.println("Game ended.");
    }
    
    /**
     * Displays the current state of the game board.
     *
     * @param board The game board to display
     */
    private void displayBoard(char[][] board) {
        System.out.println("\nCurrent board:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
    
    /**
     * Checks if the game board is completely filled.
     *
     * @param board The game board to check
     * @return true if board is full, false otherwise
     */
    private boolean isBoardFull(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == '-') {
                    return false;
                }
            }
        }
        return true;
    }
}