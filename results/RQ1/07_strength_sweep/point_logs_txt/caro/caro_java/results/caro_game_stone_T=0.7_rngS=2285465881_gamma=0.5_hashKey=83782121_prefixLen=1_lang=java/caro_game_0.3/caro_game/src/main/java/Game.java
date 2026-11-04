/**
 * Game class manages the overall game flow, including player interactions and rule enforcement.
 * It coordinates between players and the game rules to ensure proper execution of the Caro game.
 */
public class Game {
    /** First player in the game. */
    private final Player player1;
    
    /** Second player in the game. */
    private final Player player2;
    
    /** Rules manager that enforces game rules. */
    private final Rules rules;

    /**
     * Constructor initializes the game with two players and rule manager.
     */
    public Game() {
        this.player1 = new Player('X');
        this.player2 = new Player('O');
        this.rules = new Rules();
    }

    /**
     * Starts the game by initializing the game state and beginning play.
     * This method orchestrates the main game loop until the game ends.
     */
    public void startGame() {
        // Game initialization logic would go here if needed
        System.out.println("Caro game started.");
    }

    /**
     * Ends the game and performs cleanup operations.
     * This method signals the end of the game session.
     */
    public void endGame() {
        System.out.println("Caro game ended.");
    }
}