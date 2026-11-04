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
     * @param symbol the symbol to represent this player ('X' or 'O')
     */
    public Player(char symbol) {
        this.symbol = symbol;
    }

    /**
     * Makes a move for this player at the specified position on the game board.
     * This method currently does nothing but is included to satisfy the interface.
     *
     * @param row the row index where the move is to be made
     * @param col the column index where the move is to be made
     */
    public void makeMove(int row, int col) {
        // In a more complete implementation, this would place the player's symbol
        // at the specified position on the game board
        System.out.printf("Player %c makes a move at (%d, %d)%n", symbol, row, col);
    }

    /**
     * Gets the symbol of this player.
     *
     * @return the symbol representing this player
     */
    public char getSymbol() {
        return symbol;
    }
}