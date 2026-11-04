/**
 * Main class serves as the entry point for the Flappy Bird game.
 * This class initializes and starts the game.
 */
public class Main {
    
    /**
     * Entry point of the application.
     * Creates a new game instance and starts it.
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