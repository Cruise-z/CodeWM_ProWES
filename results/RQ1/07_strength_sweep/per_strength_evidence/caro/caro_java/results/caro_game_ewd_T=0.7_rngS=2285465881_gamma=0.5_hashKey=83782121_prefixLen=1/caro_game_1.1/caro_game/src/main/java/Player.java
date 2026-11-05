/**
 * Player class represents a player in the Caro game.
 * Each player has a symbol ('X' or 'O') and can make moves on the game board.
 */
public class Player {
    /** The symbol representing this player on the game board. */
    private final char symbol;

    /**
     * Constructs a new Player with the specified symbol.
     *
     * @param symbol The symbol ('X' or 'O') for this player.
     */
    public Player(char symbol) {
        this.symbol = symbol;
    }

    /**
     * Makes a move for this player at the specified position.
     * This method currently does nothing but can be extended to implement
     * actual move logic in the future.
     *
     * @param row The row index where the move is made.
     * @param col The column index where the move is made.
     */
    public void makeMove(int row, int col) {
        // Implementation for making a move would go here
        // For now, it's a placeholder method
    }

    /**
     * Gets the symbol of this player.
     *
     * @return The symbol ('X' or 'O') of this player.
     */
    public char getSymbol() {
        return symbol;
    }
}