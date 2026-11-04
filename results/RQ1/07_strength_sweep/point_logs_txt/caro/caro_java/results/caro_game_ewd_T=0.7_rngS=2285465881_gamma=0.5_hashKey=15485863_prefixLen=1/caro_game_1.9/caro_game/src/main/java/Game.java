/**
 * Game class orchestrates the Caro game flow.
 * It manages two players and applies game rules during gameplay.
 */
public class Game {
    /** First player in the game. */
    private final Player player1;
    
    /** Second player in the game. */
    private final Player player2;
    
    /** Rules engine that validates moves and checks win conditions. */
    private final Rules rules;

    /**
     * Default constructor initializes the game with two players and rules.
     */
    public Game() {
        this.player1 = new Player(1);
        this.player2 = new Player(2);
        this.rules = new Rules();
    }

    /**
     * Starts the game by initializing the game board and beginning the game loop.
     * This method represents the main game orchestration.
     */
    public void startGame() {
        // Initialize game board (assuming a 19x19 board for Caro)
        int[][] board = new int[19][19];
        
        // Game loop
        boolean gameRunning = true;
        Player currentPlayer = player1;
        
        while (gameRunning) {
            // Get move from current player
            int[] move = currentPlayer.makeMove(board);
            
            // Validate move
            if (rules.isValidMove(board, move[0], move[1])) {
                // Apply move to board
                board[move[0]][move[1]] = currentPlayer.getPlayerId();
                
                // Check win condition
                if (rules.checkWinCondition(board, move[0], move[1], currentPlayer.getPlayerId())) {
                    System.out.println("Player " + currentPlayer.getPlayerId() + " wins!");
                    gameRunning = false;
                } else {
                    // Switch player
                    currentPlayer = (currentPlayer == player1) ? player2 : player1;
                }
            } else {
                System.out.println("Invalid move. Try again.");
            }
        }
        
        // End game
        endGame();
    }

    /**
     * Ends the game and performs cleanup operations.
     * This method represents the end of game orchestration.
     */
    public void endGame() {
        System.out.println("Game ended.");
    }
}