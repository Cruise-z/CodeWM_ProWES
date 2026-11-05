/**
 * Player class represents a player in the Caro game.
 * Each player has a symbol ('X' or 'O') and can make moves on the game board.
 */
public class Player {
    /** The symbol representing this player on the game board. */
    private final char symbol;

    /**
     * Constructor initializes a player with a specific symbol.
     * 
     * @param symbol The symbol ('X' or 'O') assigned to this player.
     */
    public Player(char symbol) {
        this.symbol = symbol;
    }

    /**
     * Makes a move for this player at the specified position on the game board.
     * This method is a placeholder that demonstrates the player's action capability.
     * 
     * @param row The row index where the move is made.
     * @param col The column index where the move is made.
     * @return true if the move was successfully made, false otherwise.
     */
    public boolean makeMove(int row, int col) {
        // In a full implementation, this would interact with the game board
        // For now, we simply return true to indicate the move was accepted
        System.out.println("Player " + symbol + " makes a move at (" + row + ", " + col + ")");
        return true;
    }

    /**
     * Gets the symbol of this player.
     * 
     * @return The character symbol of this player.
     */
    public char getSymbol() {
        return symbol;
    }
}