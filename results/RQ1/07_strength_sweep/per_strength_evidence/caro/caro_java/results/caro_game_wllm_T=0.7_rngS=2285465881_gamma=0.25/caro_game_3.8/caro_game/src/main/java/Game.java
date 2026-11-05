/**
 * Game class orchestrates the Caro game lifecycle.
 * It manages two players and applies game rules during play.
 */
public class Game {
    /** First player in the game. */
    private final Player player1;
    
    /** Second player in the game. */
    private final Player player2;
    
    /** Rules instance that defines valid moves and win conditions. */
    private final Rules rules;

    /**
     * Constructs a new Game instance with two players and game rules.
     */
    public Game() {
        this.player1 = new Player('X');
        this.player2 = new Player('O');
        this.rules = new Rules();
    }

    /**
     * Starts the game by initializing the game state and beginning play.
     * This method handles the main game loop and determines when the game ends.
     */
    public void startGame() {
        // Initialize game state
        System.out.println("Starting Caro Game...");
        
        // Game loop would go here in a full implementation
        // For now, we'll simulate a basic game flow
        
        // Example of making moves
        player1.makeMove(0, 0);
        player2.makeMove(1, 1);
        
        // Check win condition
        boolean win1 = rules.checkWinCondition(player1);
        boolean win2 = rules.checkWinCondition(player2);
        
        if (win1) {
            System.out.println("Player X wins!");
        } else if (win2) {
            System.out.println("Player O wins!");
        } else {
            System.out.println("Game continues...");
        }
        
        endGame();
    }

    /**
     * Ends the game and performs cleanup operations.
     * In a more complex implementation, this might save scores or reset the board.
     */
    public void endGame() {
        System.out.println("Game ended.");
    }
}