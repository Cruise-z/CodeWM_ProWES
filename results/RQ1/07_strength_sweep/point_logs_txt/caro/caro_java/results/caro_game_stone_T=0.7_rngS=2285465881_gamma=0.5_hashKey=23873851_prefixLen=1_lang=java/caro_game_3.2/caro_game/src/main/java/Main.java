/**
 * Main class serves as the entry point for the Caro game application.
 * This class is responsible for initializing and starting the game.
 */
public class Main {
    /** The game instance that manages the game state and flow. */
    private Game game;

    /**
     * Main method to start the Caro game.
     * 
     * @param args Command line arguments (not used in this implementation).
     */
    public static void main(String[] args) {
        Main main = new Main();
        main.game = new Game();
        main.game.startGame();
    }
}