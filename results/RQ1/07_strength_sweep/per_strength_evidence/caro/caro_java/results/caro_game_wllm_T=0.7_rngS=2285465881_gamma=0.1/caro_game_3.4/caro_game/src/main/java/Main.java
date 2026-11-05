/**
 * Main class serves as the entry point for the Caro game application.
 * This class orchestrates the game flow by creating instances of Game,
 * Player, and Rules, then starts the game.
 */
public class Main {
    
    /** The game instance that manages the overall game state and flow. */
    private Game game;
    
    /**
     * Main method - the entry point of the application.
     * Creates a new game instance and starts it.
     *
     * @param args Command line arguments (not used in this implementation)
     */
    public static void main(String[] args) {
        // Create an instance of Main
        Main main = new Main();
        
        // Start the game
        main.game = new Game();
        main.game.startGame();
    }
}