/**
 * Main entry point for the Flappy Bird game.
 * This class serves as the runtime bootstrap and initializes the game.
 */
public class Main {
    
    /** The game instance that manages the game state and logic */
    private static Game game;
    
    /**
     * Entry point of the application.
     * Initializes and starts the game.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        // Initialize the game
        game = new Game();
        
        // Start the game
        game.startGame();
    }
}