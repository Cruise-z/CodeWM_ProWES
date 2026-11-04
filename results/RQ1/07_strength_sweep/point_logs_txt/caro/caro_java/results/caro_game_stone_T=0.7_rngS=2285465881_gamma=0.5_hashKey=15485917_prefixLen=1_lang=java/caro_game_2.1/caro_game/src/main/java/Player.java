/**
 * Player class represents a player in the Caro game.
 * Each player has a symbol ('X' or 'O') and can make moves on the game board.
 */
public class Player {
    /** The symbol representing this player on the game board. */
    private final char symbol;

    /**
     * Constructor for Player class.
     *
     * @param symbol the symbol representing this player ('X' or 'O')
     */
    public Player(char symbol) {
        this.symbol = symbol;
    }

    /**
     * Makes a move for this player at the specified position.
     * This method currently does nothing but serves as an interface for future implementation.
     *
     * @param row the row index where the move is made
     * @param col the column index where the move is made
     */
    public void makeMove(int row, int col) {
        // In a full implementation, this would place the player's symbol
        // at the specified position on the game board
    }

    /**
     * Gets the symbol of this player.
     *
     * @return the symbol ('X' or 'O') of this player
     */
    public char getSymbol() {
        return symbol;
    }
}