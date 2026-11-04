/**
 * Game class orchestrates the Caro game flow.
 * It manages two players and applies game rules during gameplay.
 */
public class Game {
    /** First player in the game. */
    private final Player player1;
    
    /** Second player in the game. */
    private final Player player2;
    
    /** Rules engine that validates moves and checks win conditions. */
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
     * Starts the game by initializing the game state and beginning the game loop.
     * This method represents the main game orchestration.
     */
    public void startGame() {
        // In a full implementation, this would contain the game loop
        // For now, we'll just demonstrate the basic flow
        
        System.out.println("Starting Caro game...");
        
        // Example of using the rules to validate a move
        // This is just a demonstration - in a real game, 
        // this would be part of an ongoing game loop
        boolean isValid = rules.isValidMove(0, 0);
        System.out.println("Is move (0,0) valid? " + isValid);
        
        // Example of checking win condition
        boolean hasWon = rules.checkWinCondition();
        System.out.println("Has player won? " + hasWon);
        
        endGame();
    }

    /**
     * Ends the game and performs cleanup operations.
     * This method represents the conclusion of the game lifecycle.
     */
    public void endGame() {
        System.out.println("Game ended.");
    }
}