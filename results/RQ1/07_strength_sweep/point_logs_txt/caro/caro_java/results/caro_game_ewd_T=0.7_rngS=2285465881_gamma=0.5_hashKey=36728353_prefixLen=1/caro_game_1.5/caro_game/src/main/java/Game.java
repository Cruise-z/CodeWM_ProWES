/**
 * Game class orchestrates the Caro game lifecycle.
 * It manages two players and applies game rules during gameplay.
 */
public class Game {
    /** First player in the game. */
    private final Player player1;
    
    /** Second player in the game. */
    private final Player player2;
    
    /** Rules instance that defines valid moves and win conditions. */
    private final Rules rules;

    /**
     * Default constructor initializes the game with two players and rules.
     */
    public Game() {
        this.player1 = new Player(1);
        this.player2 = new Player(2);
        this.rules = new Rules();
    }

    /**
     * Starts the game execution.
     * This method represents the main game loop where players take turns.
     */
    public void startGame() {
        // In a real implementation, this would contain the game loop logic
        // For now, we'll just simulate a simple game flow
        
        System.out.println("Game started.");
        
        // Example of how the game might progress:
        // 1. Player 1 makes a move
        player1.makeMove();
        
        // 2. Validate the move with rules
        boolean isValid = rules.isValidMove();
        
        if (isValid) {
            // 3. Check win condition after the move
            boolean hasWon = rules.checkWinCondition();
            
            if (hasWon) {
                System.out.println("Player 1 wins!");
            } else {
                // 4. Player 2 makes a move
                player2.makeMove();
                
                // 5. Validate the move with rules
                isValid = rules.isValidMove();
                
                if (isValid) {
                    // 6. Check win condition again
                    hasWon = rules.checkWinCondition();
                    
                    if (hasWon) {
                        System.out.println("Player 2 wins!");
                    }
                }
            }
        }
        
        endGame();
    }

    /**
     * Ends the game and performs cleanup operations.
     */
    public void endGame() {
        System.out.println("Game ended.");
    }
}