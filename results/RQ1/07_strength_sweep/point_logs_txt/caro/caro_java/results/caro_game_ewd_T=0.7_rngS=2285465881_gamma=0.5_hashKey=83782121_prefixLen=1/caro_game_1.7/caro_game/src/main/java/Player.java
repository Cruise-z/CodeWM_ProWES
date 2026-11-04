/**
 * Player class represents a player in the Caro game.
 * Each player has a symbol ('X' or 'O') and can make moves on the board.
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
     * Makes a move for this player at the specified position.
     * This method currently does nothing but can be extended to perform
     * actual move logic in the future.
     *
     * @param row The row index where the move is made.
     * @param col The column index where the move is made.
     */
    public void makeMove(int row, int col) {
        // Placeholder for move logic
        // In a full implementation, this would update the game board
    }

    /**
     * Gets the symbol of this player.
     *
     * @return The character symbol ('X' or 'O') of this player.
     */
    public char getSymbol() {
        return symbol;
    }
}