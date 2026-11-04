/**
 * Game class manages the overall game flow, including player management and rule enforcement.
 * It coordinates between players and the game rules to ensure proper gameplay.
 */
public class Game {
    
    /** The first player in the game. */
    private final Player player1;
    
    /** The second player in the game. */
    private final Player player2;
    
    /** The rules object that defines valid moves and win conditions. */
    private final Rules rules;
    
    /**
     * Initializes a new Game instance with two players and the game rules.
     * Default constructor creates players and rules with default settings.
     */
    public Game() {
        this.player1 = new Player("Player 1");
        this.player2 = new Player("Player 2");
        this.rules = new Rules();
    }
    
    /**
     * Starts the game by initializing the game state and beginning play.
     * This method orchestrates the game lifecycle.
     */
    public void startGame() {
        System.out.println("Starting the Caro game...");
        // In a full implementation, this would contain game loop logic
        // For now, we just initialize the players and rules
        
        // Example of how the game might proceed:
        // while (!gameEnded) {
        //     Player current = currentPlayer;
        //     Move move = current.makeMove();
        //     if (rules.isValidMove(move)) {
        //         applyMove(move);
        //         if (rules.checkWinCondition()) {
        //             announceWinner(current);
        //             break;
        //         }
        //         switchPlayer();
        //     } else {
        //         System.out.println("Invalid move. Try again.");
        //     }
        // }
    }
    
    /**
     * Ends the game and performs cleanup operations.
     * This method is called when the game concludes.
     */
    public void endGame() {
        System.out.println("Ending the Caro game...");
        // In a full implementation, this would handle cleanup and finalization
    }
}