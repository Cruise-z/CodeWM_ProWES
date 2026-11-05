/**
 * Game class manages the overall game flow, including player interactions and rule enforcement.
 * It coordinates between players and the rules engine to ensure proper game execution.
 */
public class Game {
    /** First player in the game. */
    private Player player1;
    
    /** Second player in the game. */
    private Player player2;
    
    /** Rules engine that validates moves and checks win conditions. */
    private Rules rules;

    /**
     * Constructor initializes the game with two players and the rules engine.
     */
    public Game() {
        this.player1 = new Player("Player 1");
        this.player2 = new Player("Player 2");
        this.rules = new Rules();
    }

    /**
     * Starts the game by initializing the game state and beginning the game loop.
     * This method sets up the initial conditions and begins player turns.
     */
    public void startGame() {
        // Initialize game state here if needed
        System.out.println("Game started!");
        
        // Example game loop - in a real implementation this would be more complex
        // and handle player turns, input processing, etc.
        boolean gameEnded = false;
        Player currentPlayer = player1;
        
        while (!gameEnded) {
            // Simulate a move - in practice this would come from actual player input
            int[] move = currentPlayer.makeMove();
            
            // Validate the move
            if (rules.isValidMove(move)) {
                // Process the move
                System.out.println(currentPlayer.getName() + " made a valid move at " + move[0] + "," + move[1]);
                
                // Check win condition
                if (rules.checkWinCondition(move)) {
                    System.out.println(currentPlayer.getName() + " wins!");
                    gameEnded = true;
                } else {
                    // Switch to next player
                    currentPlayer = (currentPlayer == player1) ? player2 : player1;
                }
            } else {
                System.out.println("Invalid move by " + currentPlayer.getName());
                // In a real game, we might ask for another move or end the game
            }
        }
    }

    /**
     * Ends the game and performs any necessary cleanup operations.
     * This method is called when the game concludes either through victory or other termination conditions.
     */
    public void endGame() {
        System.out.println("Game ended.");
    }
}