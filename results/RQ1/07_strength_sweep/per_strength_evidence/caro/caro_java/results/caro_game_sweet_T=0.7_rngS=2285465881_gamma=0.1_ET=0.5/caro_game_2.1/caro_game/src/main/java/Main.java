/**
 * Main class serves as the entry point for the Caro game application.
 * This class orchestrates the game flow by creating instances of Game,
 * Player, and Rules, then starts the game.
 */
public class Main {
    /** The game instance that manages the game state and flow. */
    private Game game;

    /**
     * Main method - the entry point of the application.
     * Creates a new game instance and starts it.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        // Create a new instance of the game
        Main main = new Main();
        main.game = new Game();
        
        // Start the game
        main.game.startGame();
    }
}