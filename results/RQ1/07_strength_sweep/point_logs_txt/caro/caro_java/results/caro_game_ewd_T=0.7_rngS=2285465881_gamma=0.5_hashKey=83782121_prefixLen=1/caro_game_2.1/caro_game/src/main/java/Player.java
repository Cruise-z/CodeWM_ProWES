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
     * @param symbol The symbol ('X' or 'O') for this player.
     */
    public Player(char symbol) {
        this.symbol = symbol;
    }

    /**
     * Makes a move on the game board at the specified position.
     * This method currently does nothing but can be extended to perform actual game logic.
     *
     * @param row The row index where the move is to be made.
     * @param col The column index where the move is to be made.
     */
    public void makeMove(int row, int col) {
        // In a full implementation, this would place the player's symbol on the board
        // For now, we just print a message indicating the move
        System.out.println("Player " + symbol + " makes a move at (" + row + ", " + col + ")");
    }

    /**
     * Gets the symbol of this player.
     *
     * @return The character symbol representing this player.
     */
    public char getSymbol() {
        return symbol;
    }
}