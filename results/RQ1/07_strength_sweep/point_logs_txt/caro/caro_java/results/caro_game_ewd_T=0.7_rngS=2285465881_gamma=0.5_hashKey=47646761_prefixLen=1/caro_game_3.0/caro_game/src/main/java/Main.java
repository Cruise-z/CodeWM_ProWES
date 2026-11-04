/**
 * Main class serves as the entry point for the Caro game application.
 * This class is responsible for initializing and starting the game.
 */
public class Main {
    
    /** The game instance that will be managed by this class. */
    private Game game;
    
    /**
     * Main method to start the Caro game.
     * 
     * @param args Command line arguments (not used in this implementation)
     */
    public static void main(String[] args) {
        // Create an instance of the Main class
        Main main = new Main();
        
        // Start the game
        main.game = new Game();
        main.game.startGame();
        
        // End the game
        main.game.endGame();
    }
}