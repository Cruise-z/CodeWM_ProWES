/**
 * Player class represents a player in the Caro game.
 * Each player has a symbol (either 'X' or 'O') and can make moves on the game board.
 */
public class Player {
    
    /** The symbol representing this player on the game board. */
    private final char symbol;
    
    /**
     * Constructor initializes a player with a specific symbol.
     *
     * @param symbol The symbol ('X' or 'O') assigned to this player
     */
    public Player(char symbol) {
        this.symbol = symbol;
    }
    
    /**
     * Makes a move for the player by getting input from the user.
     * This method simulates user interaction for the purpose of this implementation.
     * In a real-world scenario, this would involve actual user input handling.
     *
     * @param board The current state of the game board
     * @return An array containing the row and column indices of the move [row, col]
     */
    public int[] makeMove(char[][] board) {
        // For this implementation, we'll simulate a simple move
        // In a real application, this would involve reading user input
        
        // Find the first available empty spot on the board
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] == ' ') {
                    return new int[]{i, j};
                }
            }
        }
        
        // If no empty spot found, return a default move (should not happen in normal gameplay)
        return new int[]{0, 0};
    }
    
    /**
     * Gets the symbol of this player.
     *
     * @return The character symbol representing this player
     */
    public char getSymbol() {
        return symbol;
    }
}