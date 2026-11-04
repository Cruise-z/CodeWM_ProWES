/**
 * Game class orchestrates the Caro game lifecycle.
 * It manages two players and applies game rules during gameplay.
 */
public class Game {
    
    /** First player in the game. */
    private final Player player1;
    
    /** Second player in the game. */
    private final Player player2;
    
    /** Rules implementation for validating moves and checking win conditions. */
    private final Rules rules;
    
    /**
     * Initializes a new game with two players and rule set.
     */
    public Game() {
        this.player1 = new Player("Player 1");
        this.player2 = new Player("Player 2");
        this.rules = new Rules();
    }
    
    /**
     * Starts the game execution.
     * This method represents the core game loop where players take turns
     * and game state is updated until the game ends.
     */
    public void startGame() {
        // In a real implementation, this would contain the game loop
        // For now, we just initialize the players and rules
        System.out.println("Game started");
        
        // Example of how the orchestration might work:
        // Player current = player1;
        // while (!rules.checkWinCondition()) {
        //     current.makeMove();
        //     current = (current == player1) ? player2 : player1;
        // }
        // endGame();
    }
    
    /**
     * Ends the game and performs cleanup operations.
     * In a full implementation, this could display results or save game state.
     */
    public void endGame() {
        System.out.println("Game ended");
    }
}