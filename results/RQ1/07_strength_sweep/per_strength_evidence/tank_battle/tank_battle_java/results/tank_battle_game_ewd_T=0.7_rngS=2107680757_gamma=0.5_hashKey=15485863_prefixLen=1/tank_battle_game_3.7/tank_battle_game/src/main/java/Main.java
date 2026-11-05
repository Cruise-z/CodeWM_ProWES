/**
 * Main entry point for the Tank Game application.
 * This class serves as the runtime bootstrap and initializes the game.
 */
public class Main {
    
    /**
     * Entry point of the application.
     * Creates a new Game instance and runs it.
     * 
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        // Create a new game instance
        Game game = new Game();
        
        // Start the game loop
        game.run();
    }
}