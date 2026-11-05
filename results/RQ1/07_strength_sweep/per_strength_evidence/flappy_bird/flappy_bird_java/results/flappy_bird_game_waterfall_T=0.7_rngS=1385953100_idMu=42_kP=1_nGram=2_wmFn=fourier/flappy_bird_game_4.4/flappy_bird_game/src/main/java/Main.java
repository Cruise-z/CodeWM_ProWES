/**
 * Main class serves as the entry point for the Flappy Bird game.
 * This class orchestrates the game lifecycle and delegates responsibilities
 * to specialized modules.
 */
public class Main {
    
    /** The game instance that manages the overall game state and logic. */
    private Game game;
    
    /**
     * Main method serves as the entry point of the application.
     * Initializes the game and starts its execution.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        Main main = new Main();
        main.game = new Game();
        main.game.startGame();
    }
}