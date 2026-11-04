/**
 * Main entry point for the Snake game application.
 * This class serves as the runtime bootstrap and initializes the game.
 */
public class Main {
    
    /**
     * Entry point of the application.
     * Creates a new game instance and starts it.
     * 
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        // Create a new game instance
        Game game = new Game();
        
        // Start the game
        game.start();
    }
}