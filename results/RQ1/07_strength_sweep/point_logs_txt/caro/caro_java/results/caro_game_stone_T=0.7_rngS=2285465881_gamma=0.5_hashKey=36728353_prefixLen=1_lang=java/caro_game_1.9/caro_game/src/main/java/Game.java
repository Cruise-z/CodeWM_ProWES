/**
 * Game class orchestrates the Caro game lifecycle.
 * It manages two players and the game rules.
 */
public class Game {
    
    /** First player in the game. */
    private final Player player1;
    
    /** Second player in the game. */
    private final Player player2;
    
    /** Rules engine for validating moves and checking win conditions. */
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
     * Starts the Caro game.
     * This method handles the game loop and coordination between players.
     */
    public void startGame() {
        // In a real implementation, this would contain the game loop
        // For now, we'll just simulate a simple game flow
        
        System.out.println("Starting Caro game...");
        
        // Example of using the rules to validate a move
        boolean isValid = rules.isValidMove(3, 3);
        System.out.println("Is move (3,3) valid? " + isValid);
        
        // Example of checking win condition
        boolean hasWon = rules.checkWinCondition();
        System.out.println("Has player won? " + hasWon);
        
        System.out.println("Game ended.");
    }
    
    /**
     * Ends the Caro game.
     * Cleans up resources and performs any necessary shutdown procedures.
     */
    public void endGame() {
        System.out.println("Ending Caro game...");
        // In a real implementation, this might clean up game state or save progress
    }
}