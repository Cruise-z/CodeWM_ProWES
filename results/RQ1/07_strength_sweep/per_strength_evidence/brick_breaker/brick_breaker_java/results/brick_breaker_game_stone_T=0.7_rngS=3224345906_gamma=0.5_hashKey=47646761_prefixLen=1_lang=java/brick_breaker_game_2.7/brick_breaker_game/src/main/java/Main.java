/**
 * Main class to bootstrap the Brick Breaker game.
 * This class initializes the game and starts the game loop.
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