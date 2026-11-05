/**
 * Main class serves as the entry point for the Flappy Bird game.
 * This class is kept thin and delegates all game logic to dedicated modules.
 */
public class Main {
    /** The game instance that orchestrates the gameplay */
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