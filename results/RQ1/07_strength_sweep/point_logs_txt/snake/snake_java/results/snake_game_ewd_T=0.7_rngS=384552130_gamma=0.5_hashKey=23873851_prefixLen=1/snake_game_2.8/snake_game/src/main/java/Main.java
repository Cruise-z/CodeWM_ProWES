/**
 * Main class serves as the entry point for the Snake game application.
 * This class initializes and starts the game by creating an instance of the Game class.
 */
public class Main {
    
    /**
     * The main method is the entry point of the application.
     * It creates a new Game instance and starts the game.
     *
     * @param args Command line arguments (not used in this implementation)
     */
    public static void main(String[] args) {
        // Create a new game instance
        Game game = new Game();
        
        // Start the game
        game.start();
    }
}