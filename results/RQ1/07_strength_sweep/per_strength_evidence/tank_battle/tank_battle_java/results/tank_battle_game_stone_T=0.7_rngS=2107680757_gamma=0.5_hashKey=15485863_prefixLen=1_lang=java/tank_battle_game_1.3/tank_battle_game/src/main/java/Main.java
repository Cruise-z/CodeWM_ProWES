/**
 * Main entry point for the tank game application.
 * This class serves as the runtime bootstrap and initializes the game.
 */
public class Main {
    
    /**
     * Entry point of the application.
     * Creates a new instance of the Game class and runs it.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        // Create and start the game
        Game game = new Game();
        game.run();
    }
}