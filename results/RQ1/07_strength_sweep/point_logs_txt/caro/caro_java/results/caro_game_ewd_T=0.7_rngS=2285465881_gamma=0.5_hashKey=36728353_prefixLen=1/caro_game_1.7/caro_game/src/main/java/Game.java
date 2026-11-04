/**
 * Game class orchestrates the Caro game lifecycle.
 * It manages two players and applies game rules during gameplay.
 */
public class Game {
    /** First player in the game. */
    private final Player player1;
    
    /** Second player in the game. */
    private final Player player2;
    
    /** Rules instance that defines valid moves and win conditions. */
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
     * Starts the game execution.
     * This method represents the main game loop where players take turns
     * until the game ends either by win or draw.
     */
    public void startGame() {
        // In a real implementation, this would contain the game loop logic
        // For now, we just demonstrate the orchestration between components
        
        System.out.println("Game started");
        
        // Example of how the game might proceed:
        // 1. Player 1 makes a move
        // 2. Validate the move using rules
        // 3. Check for win condition
        // 4. Repeat for player 2
        // 5. Continue until game ends
        
        // For now, we'll simulate a simple turn-based interaction
        boolean gameOver = false;
        int currentPlayer = 1; // Player 1 starts
        
        while (!gameOver) {
            Player activePlayer = (currentPlayer == 1) ? player1 : player2;
            
            // Simulate making a move (in a real game this would be user input)
            // For testing purposes, we'll just make a dummy move
            activePlayer.makeMove();
            
            // Check if the move resulted in a win
            if (rules.checkWinCondition()) {
                System.out.println("Player " + currentPlayer + " wins!");
                gameOver = true;
            } else {
                // Switch to the other player
                currentPlayer = (currentPlayer == 1) ? 2 : 1;
            }
        }
        
        endGame();
    }

    /**
     * Ends the current game session.
     * Cleans up resources and displays final game state.
     */
    public void endGame() {
        System.out.println("Game ended");
    }
}