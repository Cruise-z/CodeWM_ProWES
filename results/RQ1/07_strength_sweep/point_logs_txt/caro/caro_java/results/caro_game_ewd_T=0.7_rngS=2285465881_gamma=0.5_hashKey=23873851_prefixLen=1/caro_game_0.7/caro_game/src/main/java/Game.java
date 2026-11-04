/**
 * Game class orchestrates the Caro game lifecycle.
 * It manages two players and the game rules.
 */
public class Game {
    /** First player in the game. */
    private final Player player1;
    
    /** Second player in the game. */
    private final Player player2;
    
    /** Rules engine that validates moves and checks win conditions. */
    private final Rules rules;

    /**
     * Constructor initializes the game with two players and rules.
     */
    public Game() {
        this.player1 = new Player("Player 1");
        this.player2 = new Player("Player 2");
        this.rules = new Rules();
    }

    /**
     * Starts the game by initializing the game state and beginning play.
     */
    public void startGame() {
        // In a real implementation, this would initialize the board and start the game loop
        System.out.println("Game started!");
        
        // Example of how the game might progress:
        // player1.makeMove();
        // rules.isValidMove();
        // rules.checkWinCondition();
        
        // For now, we'll just simulate a simple game flow
        player1.makeMove();
        player2.makeMove();
        
        // End the game
        endGame();
    }

    /**
     * Ends the game and prints a conclusion message.
     */
    public void endGame() {
        System.out.println("Game ended!");
    }
}