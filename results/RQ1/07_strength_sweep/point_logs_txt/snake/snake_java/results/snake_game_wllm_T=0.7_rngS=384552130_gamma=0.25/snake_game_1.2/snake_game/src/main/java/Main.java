/**
 * Main class serves as the entry point for the Snake game application.
 * This class initializes and starts the game.
 */
public class Main {
    
    /**
     * The main method is the entry point of the application.
     * It creates a new Game instance and starts it.
     *
     * @param args Command line arguments (not used in this implementation)
     */
    public static void main(String[] args) {
        // Create a new Game instance which will handle game orchestration
        Game game = new Game();
        
        // Start the game
        game.start();
    }
}