/**
 * Main entry point for the Flappy Bird game.
 * This class serves as the runtime bootstrap and orchestrates the game execution.
 */
public class Main {
    /** The game instance that manages the core game logic */
    private Game game;

    /**
     * Main method - entry point of the application.
     * Initializes the game and starts the game loop.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        Main main = new Main();
        main.game = new Game();
        main.game.startGame();
    }
}