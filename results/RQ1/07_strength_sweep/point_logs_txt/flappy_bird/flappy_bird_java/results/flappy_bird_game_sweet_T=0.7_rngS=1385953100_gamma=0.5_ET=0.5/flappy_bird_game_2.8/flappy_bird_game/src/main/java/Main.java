/**
 * Main entry point for the Flappy Bird game.
 * This class serves as the runtime bootstrap and delegates game logic
 * to the appropriate modules.
 */
public class Main {
    
    /** The game instance that orchestrates the game flow */
    private Game game;
    
    /**
     * Entry point of the application.
     * Initializes the game and starts the game loop.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        Main main = new Main();
        main.game = new Game();
        main.game.startGame();
    }
}