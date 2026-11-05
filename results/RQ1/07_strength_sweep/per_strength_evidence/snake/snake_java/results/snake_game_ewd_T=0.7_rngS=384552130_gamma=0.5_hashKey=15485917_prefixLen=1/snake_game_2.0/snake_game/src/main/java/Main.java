/**
 * Main entry point for the Snake game application.
 * This class serves as the runtime bootstrap and initializes the game.
 */
public class Main {
    
    /**
     * Main method - entry point of the application.
     * Creates a new Game instance and starts it.
     * 
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        // Create and start the game
        Game game = new Game();
        game.start();
    }
}