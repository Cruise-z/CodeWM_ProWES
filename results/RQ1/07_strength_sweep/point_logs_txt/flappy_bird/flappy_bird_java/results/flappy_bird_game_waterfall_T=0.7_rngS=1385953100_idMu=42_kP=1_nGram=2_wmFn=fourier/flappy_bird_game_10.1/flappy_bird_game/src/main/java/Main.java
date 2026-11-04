/**
 * Main class serves as the entry point for the Flappy Bird game.
 * This is a thin runtime bootstrap that initializes and starts the game.
 */
public class Main {
    
    /** The game instance that orchestrates the game logic. */
    private Game game;
    
    /**
     * Main method to start the Flappy Bird game.
     * 
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        Main main = new Main();
        main.game = new Game();
        main.game.startGame();
    }
}