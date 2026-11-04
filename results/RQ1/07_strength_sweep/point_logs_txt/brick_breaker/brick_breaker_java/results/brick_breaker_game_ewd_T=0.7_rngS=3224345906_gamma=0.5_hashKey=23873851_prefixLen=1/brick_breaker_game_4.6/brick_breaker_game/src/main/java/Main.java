/**
 * Main class to start the Brick Breaker game.
 * This class serves as the entry point of the application.
 */
public class Main {
    /** The game instance that manages the game state and logic. */
    private static Game game;

    /**
     * Main method to start the Brick Breaker game.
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