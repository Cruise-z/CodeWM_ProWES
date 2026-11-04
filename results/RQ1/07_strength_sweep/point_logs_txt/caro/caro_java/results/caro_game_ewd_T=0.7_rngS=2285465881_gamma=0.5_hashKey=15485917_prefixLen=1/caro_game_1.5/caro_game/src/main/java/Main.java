/**
 * Main entry point for the Caro game application.
 * This class serves as the runtime bootstrap and orchestrates the game execution.
 */
public class Main {
    /** The game instance that manages the game state and flow. */
    private Game game;

    /**
     * Entry point of the application.
     * Initializes the game and starts the game loop.
     *
     * @param args Command line arguments (not used in this implementation)
     */
    public static void main(String[] args) {
        Main main = new Main();
        main.game = new Game();
        main.game.startGame();
    }
}