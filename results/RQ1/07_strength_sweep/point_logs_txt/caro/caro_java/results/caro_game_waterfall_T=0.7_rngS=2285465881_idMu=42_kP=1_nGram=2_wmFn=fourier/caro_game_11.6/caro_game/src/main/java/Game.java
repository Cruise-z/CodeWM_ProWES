/**
 * Game class orchestrates the Caro game lifecycle.
 * It manages two players and the game rules.
 */
public class Game {
    
    /** The first player in the game. */
    private Player player1;
    
    /** The second player in the game. */
    private Player player2;
    
    /** The rules engine that governs game play. */
    private Rules rules;
    
    /**
     * Initializes a new Caro game with two players and the rules engine.
     */
    public Game() {
        this.player1 = new Player(1);
        this.player2 = new Player(2);
        this.rules = new Rules();
    }
    
    /**
     * Starts the Caro game by initializing the game state and beginning play.
     */
    public void startGame() {
        // Game initialization logic can go here if needed
        System.out.println("Caro game started.");
    }
    
    /**
     * Ends the Caro game and performs cleanup operations.
     */
    public void endGame() {
        // Game cleanup logic can go here if needed
        System.out.println("Caro game ended.");
    }
}