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
     * Makes a move for this player at the specified position on the game board.
     * This method is a placeholder and would typically interact with the game board
     * to place the player's symbol at the given coordinates.
     *
     * @param row the row index where the move is to be made
     * @param col the column index where the move is to be made
     */
    public void makeMove(int row, int col) {
        // In a complete implementation, this would place the player's symbol 
        // at the specified position on the game board
        // For now, it's a placeholder that simply prints the move information
        System.out.println("Player " + symbol + " makes a move at (" + row + ", " + col + ")");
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