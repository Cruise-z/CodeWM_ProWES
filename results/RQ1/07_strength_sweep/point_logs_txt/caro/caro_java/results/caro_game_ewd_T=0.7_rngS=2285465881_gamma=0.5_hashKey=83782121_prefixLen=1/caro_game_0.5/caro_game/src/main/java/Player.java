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
     * Makes a move at the specified position on the game board.
     * In a real implementation, this would interact with the game board.
     *
     * @param row The row index where the move is made.
     * @param col The column index where the move is made.
     */
    public void makeMove(int row, int col) {
        // In a more complex implementation, this would:
        // 1. Validate the position
        // 2. Update the game board
        // 3. Check for win condition
        // For now, we're just demonstrating the structure
        
        System.out.println("Player " + symbol + " makes a move at (" + row + ", " + col + ")");
    }

    /**
     * Gets the symbol of this player.
     *
     * @return The symbol ('X' or 'O') for this player.
     */
    public char getSymbol() {
        return symbol;
    }
}