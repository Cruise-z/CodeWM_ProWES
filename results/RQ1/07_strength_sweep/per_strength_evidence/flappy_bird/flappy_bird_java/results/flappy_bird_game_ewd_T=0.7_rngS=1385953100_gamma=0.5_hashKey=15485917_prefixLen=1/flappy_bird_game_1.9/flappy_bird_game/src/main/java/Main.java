/**
 * Main entry point for the Flappy Bird game.
 * This class serves as the runtime bootstrap and orchestrates the game execution.
 */
public class Main {
    
    /** The game instance that manages the game state and logic. */
    private Game game;
    
    /**
     * Main method to start the Flappy Bird game.
     * 
     * @param args Command line arguments (not used in this implementation)
     */
    public static void main(String[] args) {
        Main main = new Main();
        main.game = new Game();
        main.game.startGame();
    }
}