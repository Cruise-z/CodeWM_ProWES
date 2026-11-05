/**
 * Main class serves as the entry point for the Caro game application.
 * This is a thin runtime bootstrap that initializes and starts the game.
 */
public class Main {
    /** The game instance that manages the game state and flow. */
    private Game game;

    /**
     * Main method - entry point of the application.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        Main main = new Main();
        main.game = new Game();
        main.game.startGame();
    }
}