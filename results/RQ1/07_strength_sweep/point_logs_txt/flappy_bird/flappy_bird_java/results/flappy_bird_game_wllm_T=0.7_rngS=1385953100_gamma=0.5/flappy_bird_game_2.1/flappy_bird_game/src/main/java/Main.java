/**
 * Main class serves as the entry point for the Flappy Bird game.
 * This class is kept thin and delegates all game logic to dedicated modules.
 */
public class Main {
    
    /**
     * Entry point of the application.
     * Initializes and starts the game.
     * 
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        // Create a new game instance
        Game game = new Game();
        
        // Start the game
        game.startGame();
    }
}