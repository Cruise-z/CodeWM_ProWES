/**
 * Main entry point for the Flappy Bird game.
 * This class serves as the runtime bootstrap and initializes the game.
 */
public class Main {
    
    /** The game instance that manages the game state and logic */
    private Game game;
    
    /**
     * Main method to start the Flappy Bird game.
     * 
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        // Create a new game instance
        Main main = new Main();
        main.game = new Game();
        
        // Start the game
        main.game.startGame();
    }
}