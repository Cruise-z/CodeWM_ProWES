/**
 * Game class orchestrates the Caro game lifecycle.
 * It manages two players and the game rules.
 */
public class Game {
    
    /** First player in the game. */
    private final Player player1;
    
    /** Second player in the game. */
    private final Player player2;
    
    /** Rules engine for validating moves and checking win conditions. */
    private final Rules rules;
    
    /**
     * Default constructor initializes the game with two players and rules.
     */
    public Game() {
        this.player1 = new Player("Player 1");
        this.player2 = new Player("Player 2");
        this.rules = new Rules();
    }
    
    /**
     * Starts the Caro game.
     * Initializes the game state and begins the gameplay loop.
     */
    public void startGame() {
        System.out.println("Starting Caro game...");
        // In a full implementation, this would contain the main game loop
        // For now, we'll just demonstrate the basic structure
        System.out.println("Game started successfully.");
    }
    
    /**
     * Ends the Caro game.
     * Cleans up resources and displays final game state.
     */
    public void endGame() {
        System.out.println("Ending Caro game...");
        System.out.println("Game ended successfully.");
    }
}