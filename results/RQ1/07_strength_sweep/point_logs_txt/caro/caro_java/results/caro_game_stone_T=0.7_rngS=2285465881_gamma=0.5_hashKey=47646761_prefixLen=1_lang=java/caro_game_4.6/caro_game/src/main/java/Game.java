/**
 * Game class manages the overall game state and flow.
 * It coordinates between players and enforces game rules.
 */
public class Game {
    
    /** The first player in the game. */
    private Player player1;
    
    /** The second player in the game. */
    private Player player2;
    
    /** The rules object that defines valid moves and win conditions. */
    private Rules rules;
    
    /**
     * Default constructor for Game.
     * Initializes players and rules.
     */
    public Game() {
        this.player1 = new Player("Player 1");
        this.player2 = new Player("Player 2");
        this.rules = new Rules();
    }
    
    /**
     * Starts the game by initializing the game board and beginning the gameplay loop.
     */
    public void startGame() {
        // In a real implementation, this would initialize the board and start the game loop
        System.out.println("Game started.");
    }
    
    /**
     * Ends the game and cleans up resources.
     */
    public void endGame() {
        System.out.println("Game ended.");
    }
}