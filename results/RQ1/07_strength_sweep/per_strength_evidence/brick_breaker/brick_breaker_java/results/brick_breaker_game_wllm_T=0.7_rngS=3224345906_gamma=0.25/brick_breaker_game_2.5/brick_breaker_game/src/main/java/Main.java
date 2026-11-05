/**
 * Main class to start the Brick Breaker game.
 * This class serves as the entry point of the application and initializes
 * the game loop.
 */
public class Main {
    /** The game instance that manages the game state and logic. */
    private Game game;

    /**
     * Entry point of the application.
     * Creates a new game instance and starts it.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        Main main = new Main();
        main.game = new Game();
        main.game.start();
    }
}