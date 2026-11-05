/**
 * Player class represents a player in the Caro game.
 * Each player has a symbol ('X' or 'O') and can make moves on the game board.
 */
public class Player {
    
    /** The symbol representing this player on the game board. */
    private final char symbol;
    
    /**
     * Constructor for Player class.
     * Initializes the player with a specific symbol.
     *
     * @param symbol The symbol ('X' or 'O') for this player
     */
    public Player(char symbol) {
        this.symbol = symbol;
    }
    
    /**
     * Makes a move for the player on the game board.
     * This is a simple implementation that returns a fixed move.
     * In a real implementation, this would involve user input or AI logic.
     *
     * @param board The current state of the game board
     * @return An array containing the row and column indices of the move
     */
    public int[] makeMove(char[][] board) {
        // Simple implementation: always return the first available spot
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] == '-') {
                    return new int[]{i, j};
                }
            }
        }
        // Return invalid move if no empty spot found
        return new int[]{-1, -1};
    }
    
    /**
     * Gets the symbol of this player.
     *
     * @return The symbol ('X' or 'O') of this player
     */
    public char getSymbol() {
        return this.symbol;
    }
}