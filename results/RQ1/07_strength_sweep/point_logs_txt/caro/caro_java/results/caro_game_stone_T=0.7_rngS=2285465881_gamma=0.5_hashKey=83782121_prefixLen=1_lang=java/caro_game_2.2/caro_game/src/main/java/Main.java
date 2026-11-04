/**
 * Main class serves as the entry point for the Caro game application.
 * This class orchestrates the game startup and shutdown processes.
 */
public class Main {
    /** The game instance that manages the game state and flow. */
    private Game game;

    /**
     * The main method serves as the entry point of the application.
     * It initializes the game and starts the game loop.
     *
     * @param args Command line arguments (not used in this implementation).
     */
    public static void main(String[] args) {
        Main main = new Main();
        main.game = new Game();
        main.game.startGame();
        main.game.endGame();
    }
}