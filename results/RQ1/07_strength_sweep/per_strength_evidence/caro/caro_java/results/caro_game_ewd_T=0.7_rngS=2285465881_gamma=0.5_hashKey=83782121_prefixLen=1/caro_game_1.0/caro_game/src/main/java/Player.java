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
     * This method currently does nothing but can be extended to perform actual game logic.
     *
     * @param row The row index where the move is to be made.
     * @param col The column index where the move is to be made.
     */
    public void makeMove(int row, int col) {
        // In a more complete implementation, this would involve:
        // 1. Validating the move position
        // 2. Updating the game board
        // 3. Checking for win conditions
        // For now, we just print a message indicating the move was made
        System.out.println("Player " + symbol + " makes a move at (" + row + ", " + col + ")");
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