/**
 * Game class orchestrates the Caro game lifecycle.
 * It manages two players and applies game rules during gameplay.
 */
public class Game {
    /** First player in the game. */
    private Player player1;
    
    /** Second player in the game. */
    private Player player2;
    
    /** Rules engine that defines valid moves and win conditions. */
    private Rules rules;

    /**
     * Default constructor initializes the game with two players and rules.
     */
    public Game() {
        this.player1 = new Player("Player 1");
        this.player2 = new Player("Player 2");
        this.rules = new Rules();
    }

    /**
     * Starts the Caro game by initializing the game state and beginning play.
     * This method represents the main game loop.
     */
    public void startGame() {
        // In a full implementation, this would contain the game loop
        // For now, we'll just initialize and demonstrate basic functionality
        
        System.out.println("Starting Caro game...");
        System.out.println("Player 1: " + player1.getName());
        System.out.println("Player 2: " + player2.getName());
        
        // Example of using rules to validate a move
        // This is a simplified demonstration
        boolean isValid = rules.isValidMove(3, 3);
        System.out.println("Is move (3,3) valid? " + isValid);
        
        // Example of checking win condition
        boolean hasWon = rules.checkWinCondition();
        System.out.println("Has anyone won yet? " + hasWon);
        
        endGame();
    }

    /**
     * Ends the Caro game and performs cleanup operations.
     * In a real implementation, this might save scores, display results, etc.
     */
    public void endGame() {
        System.out.println("Ending Caro game.");
    }
}