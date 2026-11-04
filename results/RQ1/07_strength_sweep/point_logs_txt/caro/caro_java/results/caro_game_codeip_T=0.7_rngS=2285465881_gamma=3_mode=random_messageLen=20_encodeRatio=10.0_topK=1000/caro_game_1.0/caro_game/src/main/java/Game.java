/**
 * Game class manages the overall game flow, including player interactions and rule enforcement.
 * It coordinates between players and the game rules to ensure proper execution of the Caro game.
 */
public class Game {
    /** First player in the game. */
    private final Player player1;
    
    /** Second player in the game. */
    private final Player player2;
    
    /** Rules manager that enforces game rules. */
    private final Rules rules;

    /**
     * Constructor initializes the game with two players and rule manager.
     */
    public Game() {
        this.player1 = new Player('X');
        this.player2 = new Player('O');
        this.rules = new Rules();
    }

    /**
     * Starts the game by initializing the game board and beginning the game loop.
     * This method sets up the initial state and starts the turn-based gameplay.
     */
    public void startGame() {
        // Initialize game board here if needed
        // For now, we'll assume the board is initialized in the Player or Rules classes
        
        // Start the game loop
        boolean gameOver = false;
        Player currentPlayer = player1; // X goes first
        
        while (!gameOver) {
            // Make a move
            currentPlayer.makeMove();
            
            // Check win condition
            if (rules.checkWinCondition()) {
                System.out.println("Player " + currentPlayer.getSymbol() + " wins!");
                gameOver = true;
            } else if (rules.isBoardFull()) {
                System.out.println("It's a draw!");
                gameOver = true;
            } else {
                // Switch players
                currentPlayer = (currentPlayer == player1) ? player2 : player1;
            }
        }
    }

    /**
     * Ends the game and performs any necessary cleanup operations.
     * This method can be extended to save scores, display final results, etc.
     */
    public void endGame() {
        System.out.println("Game ended.");
    }
}