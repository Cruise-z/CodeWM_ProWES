/**
 * Main class to start the Brick Breaker game.
 * This class serves as the entry point of the application.
 */
public class Main {
    /** The game instance */
    private Game game;

    /**
     * Main method to start the Brick Breaker game.
     * Initializes the game and starts the game loop.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        Main main = new Main();
        main.game = new Game();
        main.game.start();
    }
}