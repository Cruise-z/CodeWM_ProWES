/**
 * Main class to start the Brick Breaker game.
 * This class serves as the entry point of the application.
 */
public class Main {
    
    /** The game instance */
    private static Game game;
    
    /**
     * Entry point of the application.
     * Initializes the game and starts it.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        // Initialize the game
        game = new Game();
        
        // Start the game
        game.start();
    }
}