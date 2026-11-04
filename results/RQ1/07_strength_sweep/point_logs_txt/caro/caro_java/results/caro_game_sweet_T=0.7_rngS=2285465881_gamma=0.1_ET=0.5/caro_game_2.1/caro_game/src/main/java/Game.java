/**
 * Game class manages the overall game flow, including player interactions
 * and rule enforcement. It coordinates between Player and Rules classes.
 */
public class Game {
    /** First player in the game. */
    private final Player player1;
    
    /** Second player in the game. */
    private final Player player2;
    
    /** Rules manager that enforces game rules. */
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
     * Starts the game by initializing the game state and beginning play.
     * This method orchestrates the main game loop.
     */
    public void startGame() {
        System.out.println("Starting Caro Game...");
        
        // In a real implementation, this would contain the main game loop
        // For now, we'll just demonstrate the basic flow
        
        // Example of using player and rules
        boolean isValid = rules.isValidMove(0, 0);
        System.out.println("Is move valid? " + isValid);
        
        System.out.println("Game started successfully.");
    }

    /**
     * Ends the game and performs any necessary cleanup.
     */
    public void endGame() {
        System.out.println("Ending Caro Game...");
        System.out.println("Game ended successfully.");
    }
}