/**
 * Main class serves as the entry point for the Caro game application.
 * It initializes the game components and orchestrates the game flow.
 */
public class Main {
    
    /** The game instance that manages the overall game state and flow. */
    private Game game;
    
    /**
     * Main method to start the Caro game.
     * 
     * @param args Command-line arguments (not used in this implementation).
     */
    public static void main(String[] args) {
        Main main = new Main();
        main.game = new Game();
        main.game.startGame();
        main.game.endGame();
    }
}