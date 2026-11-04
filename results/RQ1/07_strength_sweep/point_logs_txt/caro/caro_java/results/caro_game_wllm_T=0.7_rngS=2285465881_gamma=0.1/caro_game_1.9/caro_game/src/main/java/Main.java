/**
 * Main class serves as the entry point for the Caro game application.
 * This class orchestrates the game flow by creating necessary components
 * and starting the game execution.
 */
public class Main {
    
    /** The game instance that manages the game state and flow */
    private Game game;
    
    /**
     * Entry point of the Caro game application.
     * Creates a new game instance and starts the game.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        // Create a new game instance
        Game game = new Game();
        
        // Start the game
        game.startGame();
    }
}