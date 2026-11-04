/**
 * Main class serves as the entry point for the Caro game application.
 * This is a thin runtime bootstrap that initializes and starts the game.
 */
public class Main {
    /** The game instance that will be managed by this main class. */
    private Game game;

    /**
     * Main method to start the Caro game.
     * Initializes the game components and starts the game execution.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        // Create an instance of the main class
        Main main = new Main();
        
        // Start the game
        main.game = new Game();
        main.game.startGame();
    }
}