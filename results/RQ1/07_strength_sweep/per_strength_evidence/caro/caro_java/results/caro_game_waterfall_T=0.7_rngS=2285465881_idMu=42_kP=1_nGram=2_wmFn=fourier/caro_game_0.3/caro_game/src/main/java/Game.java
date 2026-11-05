/**
 * Game class orchestrates the Caro game lifecycle.
 * It manages two players and applies game rules during gameplay.
 */
public class Game {
    /** First player in the game. */
    private final Player player1;
    
    /** Second player in the game. */
    private final Player player2;
    
    /** Rules engine that defines valid moves and win conditions. */
    private final Rules rules;

    /**
     * Constructs a new Game instance with two players and rules.
     */
    public Game() {
        this.player1 = new Player(1);
        this.player2 = new Player(2);
        this.rules = new Rules();
    }

    /**
     * Starts the game execution.
     * This method handles the basic game loop and coordination between players.
     */
    public void startGame() {
        // In a real implementation, this would contain the game loop
        // For now, we'll just demonstrate the orchestration
        System.out.println("Game started");
        
        // Example of using the rules to validate a move
        // This would normally be part of a loop in a full implementation
        boolean isValid = rules.isValidMove(0, 0);
        System.out.println("Is move valid? " + isValid);
        
        // Example of checking win condition
        boolean hasWon = rules.checkWinCondition();
        System.out.println("Has player won? " + hasWon);
        
        endGame();
    }

    /**
     * Ends the game execution.
     * Cleans up resources and concludes the game session.
     */
    public void endGame() {
        System.out.println("Game ended");
    }
}