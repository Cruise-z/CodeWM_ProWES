/**
 * Main class serves as the entry point for the Caro game application.
 * This class initializes the game and manages the overall execution flow.
 */
public class Main {
    /** The game instance that orchestrates the gameplay. */
    private Game game;

    /**
     * Entry point of the Caro game application.
     * Creates a new game instance and starts the game.
     *
     * @param args Command-line arguments (not used in this implementation)
     */
    public static void main(String[] args) {
        Main main = new Main();
        main.game = new Game();
        main.game.startGame();
    }
}