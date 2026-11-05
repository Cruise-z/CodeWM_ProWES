/**
 * Main entry point for the Caro game application.
 * This class serves as the runtime bootstrap and orchestrates the game flow.
 */
public class Main {
    /** The game instance that manages the game state and flow. */
    private Game game;

    /**
     * Starts the Caro game by initializing the game and starting its execution.
     */
    public void startGame() {
        game = new Game();
        game.startGame();
    }

    /**
     * Ends the Caro game by cleaning up resources.
     */
    public void endGame() {
        game.endGame();
    }

    /**
     * Main method to run the Caro game application.
     * 
     * @param args Command line arguments (not used in this implementation)
     */
    public static void main(String[] args) {
        Main main = new Main();
        main.startGame();
        main.endGame();
    }
}