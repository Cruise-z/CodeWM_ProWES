/**
 * Game class manages the overall game state and flow.
 * It coordinates between players and enforces game rules.
 */
public class Game {
    
    /** First player in the game */
    private Player player1;
    
    /** Second player in the game */
    private Player player2;
    
    /** Rules instance that defines valid moves and win conditions */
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
     * Starts the game by initializing the game state and beginning play.
     * This method represents the main game loop.
     */
    public void startGame() {
        System.out.println("Starting Caro Game...");
        
        // In a real implementation, this would contain the main game loop
        // For now, we'll just simulate a simple game flow
        
        // Make a move for player 1
        player1.makeMove();
        
        // Make a move for player 2
        player2.makeMove();
        
        // Check win condition
        if (rules.checkWinCondition()) {
            System.out.println("Game ended with a win!");
        } else {
            System.out.println("Game continues...");
        }
        
        // End the game
        endGame();
    }
    
    /**
     * Ends the game and performs any necessary cleanup.
     */
    public void endGame() {
        System.out.println("Game has ended.");
    }
}