/**
 * Main class serves as the entry point for the Caro game application.
 * This is a thin runtime bootstrap that initializes and starts the game.
 */
public class Main {
    /** The game instance that will be managed by this main class. */
    private Game game;

    /**
     * Entry point of the application.
     * Initializes the game and starts it.
     *
     * @param args Command line arguments (not used in this implementation).
     */
    public static void main(String[] args) {
        Main main = new Main();
        main.game = new Game();
        main.game.startGame();
    }
}