/**
 * Game class manages the overall game flow, including player interactions and rule enforcement.
 * It coordinates between players and the game rules to ensure proper execution of the Caro game.
 */
public class Game {
    /** First player in the game. */
    private Player player1;
    
    /** Second player in the game. */
    private Player player2;
    
    /** Rules instance that defines the game's validity checks and win conditions. */
    private Rules rules;

    /**
     * Initializes a new Game instance with two players and the game rules.
     * Sets up the players and rules needed for the game to function.
     */
    public Game() {
        this.player1 = new Player("Player 1");
        this.player2 = new Player("Player 2");
        this.rules = new Rules();
    }

    /**
     * Starts the game by initializing the game state and beginning the game loop.
     * This method orchestrates the beginning of the game and sets up necessary components.
     */
    public void startGame() {
        // Game initialization logic can be added here if needed
        System.out.println("Game started.");
    }

    /**
     * Ends the game by cleaning up resources and signaling the end of the game.
     * This method handles the finalization of the game state.
     */
    public void endGame() {
        System.out.println("Game ended.");
    }
}