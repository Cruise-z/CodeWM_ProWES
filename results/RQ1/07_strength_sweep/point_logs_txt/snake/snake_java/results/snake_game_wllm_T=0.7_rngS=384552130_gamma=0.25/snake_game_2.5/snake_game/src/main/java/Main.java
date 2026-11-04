/**
 * Main class serves as the entry point for the Snake game application.
 * This class initializes and starts the game.
 */
public class Main {
    
    /**
     * Entry point of the application.
     * Creates a new Game instance and starts it.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        // Create a new game instance
        Game game = new Game();
        
        // Start the game
        game.start();
    }
}