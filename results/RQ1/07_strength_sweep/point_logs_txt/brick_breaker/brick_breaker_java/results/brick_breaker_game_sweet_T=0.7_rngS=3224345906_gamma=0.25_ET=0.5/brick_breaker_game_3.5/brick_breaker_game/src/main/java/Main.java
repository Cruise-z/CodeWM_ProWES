/**
 * Main class to start the Brick Breaker game.
 * This class serves as the entry point for the application,
 * initializing the game and starting the game loop.
 */
public class Main {
    /** The game instance that manages the game state and logic. */
    private Game game;

    /**
     * Main method to start the Brick Breaker game.
     * Creates a new game instance and starts it.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        Main main = new Main();
        main.game = new Game();
        main.game.start();
    }
}