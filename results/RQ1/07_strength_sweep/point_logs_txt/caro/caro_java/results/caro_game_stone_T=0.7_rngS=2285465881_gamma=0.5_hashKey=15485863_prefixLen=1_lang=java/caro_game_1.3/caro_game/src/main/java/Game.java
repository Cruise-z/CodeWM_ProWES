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
        System.out.println("Game started.");
        
        // Example of using player and rules
        // This would normally be in a loop until game ends
        boolean gameEnded = false;
        int currentPlayer = 1;
        
        while (!gameEnded) {
            Player current = (currentPlayer == 1) ? player1 : player2;
            // In a real implementation, we would get actual moves from players
            // For now, we're just showing the structure
            
            // Validate move (placeholder)
            boolean isValid = rules.isValidMove(0, 0); // placeholder coordinates
            
            if (isValid) {
                // Process move
                System.out.println("Player " + currentPlayer + " made a move.");
                
                // Check win condition
                if (rules.checkWinCondition()) {
                    System.out.println("Player " + currentPlayer + " wins!");
                    gameEnded = true;
                } else {
                    // Switch players
                    currentPlayer = (currentPlayer == 1) ? 2 : 1;
                }
            } else {
                System.out.println("Invalid move by player " + currentPlayer);
                // In a real implementation, we might ask for another move
            }
        }
        
        endGame();
    }

    /**
     * Ends the game and performs cleanup operations.
     * This method represents the finalization of the game lifecycle.
     */
    public void endGame() {
        System.out.println("Game ended.");
    }
}