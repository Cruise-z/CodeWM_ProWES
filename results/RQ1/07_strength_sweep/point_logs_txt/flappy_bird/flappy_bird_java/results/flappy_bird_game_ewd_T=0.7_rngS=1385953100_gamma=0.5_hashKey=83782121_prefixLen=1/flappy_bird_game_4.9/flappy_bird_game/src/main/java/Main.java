/**
 * Main entry point for the Flappy Bird game.
 * This class serves as the runtime bootstrap and orchestrates the game execution.
 */
public class Main {
    /** The game instance that manages the core game logic. */
    private static Game game;

    /**
     * Entry point of the application.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        // Initialize the game
        game = new Game();
        
        // Start the game loop
        game.startGame();
    }
}