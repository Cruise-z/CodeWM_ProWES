/**
 * Main class serves as the entry point for the Caro game application.
 * It orchestrates the game lifecycle by creating instances of Game, Player,
 * and Rules, then starts the game.
 */
public class Main {
    /** The game instance that manages the game state and flow. */
    private Game game;

    /**
     * Entry point of the Caro game application.
     * Creates a new game instance and starts it.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        Main main = new Main();
        main.game = new Game();
        main.game.startGame();
    }
}