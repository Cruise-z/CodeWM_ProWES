/**
 * Main entry point for the Caro game application.
 * This class serves as the runtime bootstrap and orchestrates the game execution.
 */
public class Main {
    /** The game instance that manages the game state and flow. */
    private Game game;

    /**
     * Main method to start the Caro game.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        Main main = new Main();
        main.game = new Game();
        main.game.startGame();
        main.game.endGame();
    }
}