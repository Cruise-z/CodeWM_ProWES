/**
 * Main entry point for the Flappy Bird game.
 * This class serves as the runtime bootstrap and initializes the game.
 */
public class Main {
    
    /**
     * Main method - entry point of the application.
     * Initializes and starts the game.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        // Create a new game instance
        Game game = new Game();
        
        // Start the game
        game.startGame();
    }
}