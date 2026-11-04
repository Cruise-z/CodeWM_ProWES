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
     * Default constructor initializes the game components.
     */
    public Game() {
        this.player1 = new Player("Player 1");
        this.player2 = new Player("Player 2");
        this.rules = new Rules();
    }
    
    /**
     * Starts the game by initializing the game state and beginning the gameplay loop.
     */
    public void startGame() {
        System.out.println("Starting Caro Game...");
        // In a more complex implementation, this would contain the main game loop
        // For now, we'll just simulate a simple turn-based gameplay
        player1.makeMove();
        player2.makeMove();
    }
    
    /**
     * Ends the game and cleans up resources.
     */
    public void endGame() {
        System.out.println("Ending Caro Game...");
    }
}