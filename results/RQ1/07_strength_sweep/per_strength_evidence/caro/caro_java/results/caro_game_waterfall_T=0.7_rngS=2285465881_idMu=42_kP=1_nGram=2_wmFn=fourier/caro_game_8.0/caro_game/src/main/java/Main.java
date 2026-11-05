/**
 * Main class serves as the entry point for the Caro game application.
 * It initializes the game components and orchestrates the game flow.
 */
public class Main {
    
    /** The game instance that manages the overall game state and flow. */
    private Game game;
    
    /**
     * Main method to start the Caro game.
     * 
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        // Create a new instance of the main class
        Main main = new Main();
        
        // Start the game
        main.game = new Game();
        main.game.startGame();
        
        // End the game
        main.game.endGame();
    }
}