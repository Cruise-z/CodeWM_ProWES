/**
 * Main class serves as the entry point for the Caro game application.
 * This class orchestrates the game startup and shutdown processes.
 */
public class Main {
    
    /** The game instance that manages the game state and flow. */
    private Game game;
    
    /**
     * The main method is the entry point of the application.
     * It initializes the game and starts the game execution.
     *
     * @param args Command line arguments (not used in this implementation)
     */
    public static void main(String[] args) {
        // Create an instance of the main class
        Main main = new Main();
        
        // Start the game
        main.game = new Game();
        main.game.startGame();
        
        // End the game
        main.game.endGame();
    }
}