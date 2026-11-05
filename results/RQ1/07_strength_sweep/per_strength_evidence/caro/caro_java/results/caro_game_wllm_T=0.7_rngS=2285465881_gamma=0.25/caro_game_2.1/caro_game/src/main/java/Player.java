/**
 * Player class represents a player in the Caro game.
 * Each player has a symbol ('X' or 'O') that is used to mark the board.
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
     * Gets the symbol of this player.
     *
     * @return The symbol of this player.
     */
    public char getSymbol() {
        return symbol;
    }

    /**
     * Makes a move in the game.
     * This method would typically interact with the game board,
     * but for this implementation, it just prints a message.
     *
     * @param row The row index where the move is made.
     * @param col The column index where the move is made.
     */
    public void makeMove(int row, int col) {
        System.out.println("Player " + symbol + " makes a move at (" + row + ", " + col + ")");
    }
}