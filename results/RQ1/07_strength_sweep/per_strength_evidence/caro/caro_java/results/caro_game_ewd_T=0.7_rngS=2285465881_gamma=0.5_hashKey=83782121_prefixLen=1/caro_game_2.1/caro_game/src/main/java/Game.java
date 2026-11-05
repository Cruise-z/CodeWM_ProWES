/**
 * Game class orchestrates the Caro game lifecycle.
 * It manages two players and the game rules.
 */
public class Game {
    /** First player in the game. */
    private final Player player1;
    
    /** Second player in the game. */
    private final Player player2;
    
    /** Rules manager for validating moves and checking win conditions. */
    private final Rules rules;

    /**
     * Constructor initializes the game with two players and rules.
     */
    public Game() {
        this.player1 = new Player('X');
        this.player2 = new Player('O');
        this.rules = new Rules();
    }

    /**
     * Starts the game by initializing the game state and beginning play.
     */
    public void startGame() {
        // Game initialization logic can be added here if needed
        System.out.println("Caro game started.");
    }

    /**
     * Ends the game by cleaning up resources and displaying final results.
     */
    public void endGame() {
        // Game cleanup logic can be added here if needed
        System.out.println("Caro game ended.");
    }
}