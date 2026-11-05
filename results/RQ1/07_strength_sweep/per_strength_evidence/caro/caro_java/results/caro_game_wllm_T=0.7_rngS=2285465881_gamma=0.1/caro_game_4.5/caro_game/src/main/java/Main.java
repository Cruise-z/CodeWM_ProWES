/**
 * Main class serves as the entry point for the Caro game application.
 * This class orchestrates the game flow by initializing the game components
 * and managing the game lifecycle.
 */
public class Main {
    
    /** The game instance that manages the game state and flow */
    private Game game;
    
    /**
     * Entry point of the Caro game application.
     * Initializes the game and starts the game execution.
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