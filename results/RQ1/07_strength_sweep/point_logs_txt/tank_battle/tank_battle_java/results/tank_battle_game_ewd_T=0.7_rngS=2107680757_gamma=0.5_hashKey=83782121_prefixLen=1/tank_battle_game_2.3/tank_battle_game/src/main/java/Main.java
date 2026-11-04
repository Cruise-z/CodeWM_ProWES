/**
 * Main entry point for the Tank Game application.
 * This class serves as the runtime bootstrap and initializes the game.
 */
public class Main {
    /**
     * The main method serves as the entry point of the application.
     * It creates a new Game instance and runs it.
     *
     * @param args Command line arguments (not used in this implementation)
     */
    public static void main(String[] args) {
        // Create a new Game instance to start the game
        Game game = new Game();
        
        // Run the game
        game.run();
    }
}