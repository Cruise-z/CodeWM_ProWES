/**
 * Game class manages the overall game flow, including player interactions and rule enforcement.
 * It coordinates between players and the game rules to ensure proper gameplay.
 */
public class Game {
    /** First player in the game. */
    private final Player player1;
    
    /** Second player in the game. */
    private final Player player2;
    
    /** Game rules validator and win condition checker. */
    private final Rules rules;

    /**
     * Constructor initializes the game with two players and the rules.
     */
    public Game() {
        this.player1 = new Player("Player 1");
        this.player2 = new Player("Player 2");
        this.rules = new Rules();
    }

    /**
     * Starts the game by initializing the game state and beginning the game loop.
     */
    public void startGame() {
        // In a real implementation, this would contain the game loop
        // For now, we'll just print a message indicating the game has started
        System.out.println("Game started!");
        
        // Example of how the game might progress:
        // player1.makeMove();
        // rules.isValidMove();
        // rules.checkWinCondition();
        // player2.makeMove();
        // ... continue until game ends
        
        // For this exercise, we'll simulate a simple game flow
        player1.makeMove();
        player2.makeMove();
        
        // Check win condition at the end
        if (rules.checkWinCondition()) {
            System.out.println("Game ended with a win!");
        } else {
            System.out.println("Game ended without a winner.");
        }
    }

    /**
     * Ends the game and cleans up resources if necessary.
     */
    public void endGame() {
        System.out.println("Game ended.");
    }
}