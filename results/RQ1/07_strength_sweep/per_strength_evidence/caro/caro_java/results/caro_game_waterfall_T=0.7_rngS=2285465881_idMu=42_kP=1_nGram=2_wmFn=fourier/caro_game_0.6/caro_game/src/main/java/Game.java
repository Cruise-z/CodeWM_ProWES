/**
 * Game class orchestrates the Caro game lifecycle.
 * It manages two players and the game rules.
 */
public class Game {
    /** First player in the game. */
    private final Player player1;
    
    /** Second player in the game. */
    private final Player player2;
    
    /** Rules engine that governs the game. */
    private final Rules rules;

    /**
     * Constructor initializes the game with two players and the rules.
     */
    public Game() {
        this.player1 = new Player("Player 1");
        this.player2 = new Player("Player 2");
        this.rules = new Rules();
    }

    /**
     * Starts the game execution.
     * This method represents the main game loop.
     */
    public void startGame() {
        // In a real implementation, this would contain the game loop
        // For now, we'll just print a message indicating the game has started
        System.out.println("Game started!");
        
        // Example of using the rules to validate a move
        // This is just a placeholder for actual game logic
        boolean isValid = rules.isValidMove(0, 0);
        System.out.println("Is move valid? " + isValid);
        
        // Example of checking win condition
        boolean hasWon = rules.checkWinCondition();
        System.out.println("Has player won? " + hasWon);
    }

    /**
     * Ends the game execution.
     * This method would handle cleanup and game termination.
     */
    public void endGame() {
        System.out.println("Game ended!");
    }
}