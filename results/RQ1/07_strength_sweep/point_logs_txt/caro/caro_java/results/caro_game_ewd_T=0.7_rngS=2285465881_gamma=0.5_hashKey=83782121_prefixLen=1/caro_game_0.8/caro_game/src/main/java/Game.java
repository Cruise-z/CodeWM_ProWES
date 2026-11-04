/**
 * Game class manages the overall game flow, including player interactions and rule enforcement.
 * It coordinates between players and the rules engine to ensure proper game execution.
 */
public class Game {
    /** The first player in the game. */
    private final Player player1;
    
    /** The second player in the game. */
    private final Player player2;
    
    /** The rules engine that validates moves and checks win conditions. */
    private final Rules rules;

    /**
     * Constructs a new Game instance with two players and a rules engine.
     */
    public Game() {
        this.player1 = new Player('X');
        this.player2 = new Player('O');
        this.rules = new Rules();
    }

    /**
     * Starts the game by initializing the game state and beginning play.
     * This method handles the main game loop until the game ends.
     */
    public void startGame() {
        // Game initialization logic would go here if needed
        System.out.println("Game started!");
    }

    /**
     * Ends the game by cleaning up resources and displaying final results.
     * This method should be called when the game concludes.
     */
    public void endGame() {
        System.out.println("Game ended!");
    }
}