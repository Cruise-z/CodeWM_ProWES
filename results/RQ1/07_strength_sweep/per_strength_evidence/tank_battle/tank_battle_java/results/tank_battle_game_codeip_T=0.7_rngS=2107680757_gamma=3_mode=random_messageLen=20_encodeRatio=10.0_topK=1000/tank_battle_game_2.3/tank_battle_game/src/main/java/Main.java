/**
 * Main entry point for the tank game application.
 * This class serves as the runtime bootstrap and initializes the game.
 */
public class Main {
    
    /**
     * Entry point of the application.
     * Creates a new Game instance and starts the game loop.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        // Create a new game instance
        Game game = new Game();
        
        // Start the game
        game.run();
    }
}