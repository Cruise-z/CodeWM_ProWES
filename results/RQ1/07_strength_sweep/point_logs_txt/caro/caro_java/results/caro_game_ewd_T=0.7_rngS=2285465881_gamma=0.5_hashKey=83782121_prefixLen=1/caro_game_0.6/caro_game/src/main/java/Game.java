/**
 * Game class manages the overall game flow, including player interactions and rule enforcement.
 * It coordinates between players and the rules engine to ensure proper game execution.
 */
public class Game {
    /** The first player in the game. */
    private final Player player1;
    
    /** The second player in the game. */
    private final Player player2;
    
    /** The rules engine that validates moves and checks win conditions. */
    private final Rules rules;

    /**
     * Constructs a new Game instance with two players and a rules engine.
     */
    public Game() {
        this.player1 = new Player('X');
        this.player2 = new Player('O');
        this.rules = new Rules();
    }

    /**
     * Starts the game by initializing the game state and beginning play.
     * This method orchestrates the main game loop until the game ends.
     */
    public void startGame() {
        // In a more complex implementation, this would contain the main game loop
        // For now, we'll just simulate a simple game flow
        
        // Example move sequence for demonstration purposes
        player1.makeMove(0, 0);
        player2.makeMove(1, 1);
        player1.makeMove(0, 1);
        player2.makeMove(1, 0);
        
        // Check win condition after each move in a real implementation
        // For now, we're just demonstrating the structure
    }

    /**
     * Ends the game and performs any necessary cleanup or finalization.
     */
    public void endGame() {
        // In a more complex implementation, this might display results or save state
        System.out.println("Game ended.");
    }
}