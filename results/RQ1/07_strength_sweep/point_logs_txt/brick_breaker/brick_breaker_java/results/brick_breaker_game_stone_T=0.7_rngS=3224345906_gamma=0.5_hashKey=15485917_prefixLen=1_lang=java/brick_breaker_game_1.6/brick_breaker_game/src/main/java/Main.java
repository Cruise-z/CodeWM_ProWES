/**
 * Main class serves as the entry point for the Brick Breaker game.
 * It initializes the game and starts the main execution loop.
 */
public class Main {
    /** The game instance that manages the game state and logic. */
    private Game game;

    /**
     * Main method - entry point of the application.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        Main main = new Main();
        main.game = new Game();
        main.game.start();
    }
}