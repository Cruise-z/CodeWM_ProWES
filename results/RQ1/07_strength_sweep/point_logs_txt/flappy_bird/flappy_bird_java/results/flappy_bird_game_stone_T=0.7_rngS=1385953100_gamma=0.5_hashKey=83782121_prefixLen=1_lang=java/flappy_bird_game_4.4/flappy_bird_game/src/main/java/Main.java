/**
 * Main entry point for the Flappy Bird game.
 * This class serves as the runtime bootstrap and delegates game logic
 * to the appropriate modules.
 */
public class Main {
    /** The game instance that manages the overall game state and flow */
    private Game game;

    /**
     * Main method - entry point of the application.
     * Initializes and starts the game.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        Main main = new Main();
        main.game = new Game();
        main.game.startGame();
    }
}