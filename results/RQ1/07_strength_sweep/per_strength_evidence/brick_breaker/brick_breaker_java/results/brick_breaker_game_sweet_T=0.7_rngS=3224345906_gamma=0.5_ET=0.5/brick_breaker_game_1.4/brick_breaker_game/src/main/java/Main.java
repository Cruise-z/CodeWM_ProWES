/**
 * Main class to bootstrap the Brick Breaker game.
 * This class initializes the game and starts the game loop.
 */
public class Main {
    /** The game instance */
    private Game game;

    /**
     * Entry point of the application.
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