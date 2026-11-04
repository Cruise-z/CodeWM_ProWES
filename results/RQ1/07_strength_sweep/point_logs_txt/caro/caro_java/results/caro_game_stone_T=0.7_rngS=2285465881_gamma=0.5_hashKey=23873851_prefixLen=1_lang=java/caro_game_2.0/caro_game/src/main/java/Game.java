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
     * Starts the game by initializing the game state and beginning the gameplay loop.
     */
    public void startGame() {
        // In a real implementation, this would contain the main game loop
        // For now, we'll just print a message indicating the game has started
        System.out.println("Game started!");
        
        // Example of how the game might progress:
        // player1.makeMove();
        // rules.isValidMove();
        // rules.checkWinCondition();
        // player2.makeMove();
        // ... continue until game ends
        
        // For now, we'll simulate a simple game ending
        endGame();
    }

    /**
     * Ends the game and prints a message indicating the game has ended.
     */
    public void endGame() {
        System.out.println("Game ended!");
    }
}