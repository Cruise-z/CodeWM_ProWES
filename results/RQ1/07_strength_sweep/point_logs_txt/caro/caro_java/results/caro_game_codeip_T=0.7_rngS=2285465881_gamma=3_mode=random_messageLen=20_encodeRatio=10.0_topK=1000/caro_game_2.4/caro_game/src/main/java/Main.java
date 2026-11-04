/**
 * Main class serves as the entry point for the Caro game application.
 * This class orchestrates the game startup and shutdown processes.
 */
public class Main {
    /** The game instance that will be managed by this main class. */
    private Game game;

    /**
     * Entry point of the Caro game application.
     * Initializes the game and starts its execution cycle.
     *
     * @param args Command-line arguments (not used in this implementation).
     */
    public static void main(String[] args) {
        Main main = new Main();
        main.game = new Game();
        main.game.startGame();
        main.game.endGame();
    }
}