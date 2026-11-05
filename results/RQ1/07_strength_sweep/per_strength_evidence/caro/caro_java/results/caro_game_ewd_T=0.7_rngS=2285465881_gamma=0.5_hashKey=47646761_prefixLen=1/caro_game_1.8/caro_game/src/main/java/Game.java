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
     * Constructor initializes the game with two players and rules.
     */
    public Game() {
        this.player1 = new Player(1);
        this.player2 = new Player(2);
        this.rules = new Rules();
    }
    
    /**
     * Starts the Caro game by initializing the game state and beginning play.
     */
    public void startGame() {
        // In a real implementation, this would initialize the board and start the game loop
        System.out.println("Caro game started.");
        
        // Example of how the game might proceed:
        // - Initialize empty board
        // - Loop until win condition met or draw
        //   - Player 1 makes move
        //   - Validate move
        //   - Check win condition
        //   - Switch to Player 2
        //   - Repeat
        
        // For now, just simulate a simple game flow
        boolean gameEnded = false;
        int currentPlayer = 1; // Player 1 starts
        
        while (!gameEnded) {
            Player current = (currentPlayer == 1) ? player1 : player2;
            
            // Simulate making a move (in a real implementation, this would come from input)
            // For testing purposes, we'll just make some moves
            if (currentPlayer == 1) {
                // Player 1 makes a move at position (0,0)
                if (rules.isValidMove(0, 0)) {
                    System.out.println("Player 1 made a move at (0,0)");
                    if (rules.checkWinCondition(0, 0, 1)) {
                        System.out.println("Player 1 wins!");
                        gameEnded = true;
                    }
                    currentPlayer = 2;
                }
            } else {
                // Player 2 makes a move at position (1,1)
                if (rules.isValidMove(1, 1)) {
                    System.out.println("Player 2 made a move at (1,1)");
                    if (rules.checkWinCondition(1, 1, 2)) {
                        System.out.println("Player 2 wins!");
                        gameEnded = true;
                    }
                    currentPlayer = 1;
                }
            }
            
            // Break after a few moves to prevent infinite loop during testing
            if (player1.getMovesCount() + player2.getMovesCount() > 5) {
                gameEnded = true;
                System.out.println("Game ended in a draw.");
            }
        }
        
        endGame();
    }
    
    /**
     * Ends the Caro game and performs cleanup operations.
     */
    public void endGame() {
        System.out.println("Caro game ended.");
    }
}