/**
 * Main class to bootstrap the Brick Breaker game.
 * This class initializes the game and starts the main execution loop.
 */
public class Main {
    /** The game instance that manages the game state and logic. */
    private Game game;

    /**
     * Main method serves as the entry point of the application.
     * Initializes the game and starts it.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        // Create an instance of the main class
        Main main = new Main();
        // Initialize the game
        main.game = new Game();
        // Start the game
        main.game.start();
    }
}