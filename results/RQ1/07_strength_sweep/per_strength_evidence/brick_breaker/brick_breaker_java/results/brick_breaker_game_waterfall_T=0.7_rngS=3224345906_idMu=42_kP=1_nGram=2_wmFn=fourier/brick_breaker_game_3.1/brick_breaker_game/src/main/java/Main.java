/**
 * Main class to bootstrap the Brick Breaker game.
 * This class initializes the game and starts the main execution loop.
 */
public class Main {
    /** The game instance that manages the game state and logic. */
    private Game game;

    /**
     * Main method to start the Brick Breaker game.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        Main main = new Main();
        main.game = new Game();
        main.game.start();
    }
}