/**
 * Game class manages the overall game flow, including player interactions and rule enforcement.
 * It coordinates between players and the game rules to ensure proper execution of the Caro game.
 */
public class Game {
    /** First player in the game. */
    private Player player1;
    
    /** Second player in the game. */
    private Player player2;
    
    /** Rules instance that defines the game rules and win conditions. */
    private Rules rules;

    /**
     * Initializes a new Game instance with two players and the game rules.
     */
    public Game() {
        this.player1 = new Player("Player 1");
        this.player2 = new Player("Player 2");
        this.rules = new Rules();
    }

    /**
     * Starts the game by initializing the game state and beginning the game loop.
     * This method orchestrates the game flow until the game ends.
     */
    public void startGame() {
        // Game initialization logic can be added here if needed
        System.out.println("Game started.");
    }

    /**
     * Ends the game and performs any necessary cleanup or finalization.
     * This method signals the end of the game session.
     */
    public void endGame() {
        System.out.println("Game ended.");
    }
}