/**
 * Game class orchestrates the Caro game gameplay.
 * It manages the players, rules, and game lifecycle.
 */
public class Game {
    /** First player in the game. */
    private Player player1;
    
    /** Second player in the game. */
    private Player player2;
    
    /** Rules instance that defines the game rules. */
    private Rules rules;

    /**
     * Starts the Caro game.
     * Initializes players and rules, then begins the game loop.
     */
    public void startGame() {
        // Initialize players
        player1 = new Player("Player 1");
        player2 = new Player("Player 2");
        
        // Initialize rules
        rules = new Rules();
        
        // Game loop would go here in a full implementation
        // For now, we just demonstrate the initialization
        
        System.out.println("Caro game started!");
        System.out.println("Player 1: " + player1.getName());
        System.out.println("Player 2: " + player2.getName());
        
        // Example of using rules
        boolean isValid = rules.isValidMove(3, 3);
        System.out.println("Is move (3,3) valid? " + isValid);
        
        // Example of checking win condition
        boolean hasWon = rules.checkWinCondition();
        System.out.println("Has anyone won? " + hasWon);
        
        endGame();
    }

    /**
     * Ends the Caro game.
     * Cleans up resources and displays final results.
     */
    public void endGame() {
        System.out.println("Caro game ended.");
    }
}