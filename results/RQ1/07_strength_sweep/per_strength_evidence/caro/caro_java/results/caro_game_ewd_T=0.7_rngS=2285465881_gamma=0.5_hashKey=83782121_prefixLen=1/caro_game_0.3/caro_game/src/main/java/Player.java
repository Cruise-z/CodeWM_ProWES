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
     * Makes a move for the player at the specified position on the game board.
     * This method represents the player's action in the game.
     *
     * @param row The row index where the move is made.
     * @param col The column index where the move is made.
     * @return A string representation of the move made by the player.
     */
    public String makeMove(int row, int col) {
        return "Player " + symbol + " makes a move at (" + row + ", " + col + ")";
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