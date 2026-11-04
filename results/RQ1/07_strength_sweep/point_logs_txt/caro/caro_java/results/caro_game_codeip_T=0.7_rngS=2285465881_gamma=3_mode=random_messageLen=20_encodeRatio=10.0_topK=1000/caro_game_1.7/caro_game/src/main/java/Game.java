/**
 * Game class orchestrates the Caro game lifecycle.
 * It manages two players and applies game rules during gameplay.
 */
public class Game {
    /** First player in the game. */
    private final Player player1;
    
    /** Second player in the game. */
    private final Player player2;
    
    /** Rules manager for validating moves and checking win conditions. */
    private final Rules rules;

    /**
     * Constructs a new Game instance with two players and rule manager.
     */
    public Game() {
        this.player1 = new Player("Player 1");
        this.player2 = new Player("Player 2");
        this.rules = new Rules();
    }

    /**
     * Starts the game by initializing the game state and beginning play.
     * This method handles the main game loop until a win condition is met.
     */
    public void startGame() {
        // Initialize game state here if needed
        System.out.println("Game started.");
        
        // Example game flow - in a real implementation this would be more complex
        // and handle turn taking, move validation, and win checking
        boolean gameEnded = false;
        int currentPlayer = 1; // 1 for player1, 2 for player2
        
        while (!gameEnded) {
            Player activePlayer = (currentPlayer == 1) ? player1 : player2;
            
            // In a real implementation, this would involve actual move input
            // For now we'll simulate a simple move
            System.out.println(activePlayer.getName() + "'s turn");
            
            // Simulate making a move
            // This would typically involve calling activePlayer.makeMove()
            // and then validating the move with rules.isValidMove()
            
            // Check win condition
            // This would typically involve calling rules.checkWinCondition()
            
            // Switch player for next turn
            currentPlayer = (currentPlayer == 1) ? 2 : 1;
            
            // For demo purposes, end after a few turns
            // In a real game, this would be based on actual win conditions
            if (currentPlayer == 1) {
                gameEnded = true;
            }
        }
        
        System.out.println("Game ended.");
    }

    /**
     * Ends the game and performs cleanup operations.
     * This method should be called when the game concludes.
     */
    public void endGame() {
        System.out.println("Game finished.");
    }
}