/**
 * Main class serves as the entry point for the tank game application.
 * This class initializes and runs the game.
 */
public class Main {
    
    /**
     * Main method - entry point of the application.
     * Creates a new Game instance and starts the game loop.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        // Create a new game instance
        Game game = new Game();
        
        // Start the game
        game.run();
    }
}