/**
 * Game class manages the overall game flow, including player management and rule enforcement.
 * It coordinates between players and the game rules to ensure proper gameplay.
 */
public class Game {
    
    /** The first player in the game. */
    private final Player player1;
    
    /** The second player in the game. */
    private final Player player2;
    
    /** The rules instance that defines valid moves and win conditions. */
    private final Rules rules;
    
    /**
     * Initializes a new game with two players and the game rules.
     */
    public Game() {
        this.player1 = new Player("Player 1");
        this.player2 = new Player("Player 2");
        this.rules = new Rules();
    }
    
    /**
     * Starts the game by initializing the game state and beginning play.
     * This method orchestrates the game flow until the game ends.
     */
    public void startGame() {
        // In a real implementation, this would contain game loop logic
        // For now, we'll just simulate a basic game flow
        
        // Example of how the game might progress:
        // 1. Player 1 makes a move
        // 2. Validate the move
        // 3. Check for win condition
        // 4. Switch to Player 2
        // 5. Repeat until game ends
        
        System.out.println("Game started.");
    }
    
    /**
     * Ends the game and performs any necessary cleanup.
     * This method is called when the game concludes.
     */
    public void endGame() {
        System.out.println("Game ended.");
    }
}