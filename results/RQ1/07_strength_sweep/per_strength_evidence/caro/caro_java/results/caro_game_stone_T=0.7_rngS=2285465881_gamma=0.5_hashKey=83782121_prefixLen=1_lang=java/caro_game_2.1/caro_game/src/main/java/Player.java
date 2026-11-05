/**
 * Player class represents a player in the Caro game.
 * Each player has a symbol ('X' or 'O') and can make moves on the board.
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
     * @return The symbol representing this player.
     */
    public char getSymbol() {
        return symbol;
    }

    /**
     * Makes a move for this player at the specified position.
     * This method currently just prints a message indicating the move.
     * In a full implementation, this would update the game board.
     * 
     * @param row The row index where the move is made.
     * @param col The column index where the move is made.
     */
    public void makeMove(int row, int col) {
        System.out.println("Player " + symbol + " makes a move at (" + row + ", " + col + ")");
    }
}