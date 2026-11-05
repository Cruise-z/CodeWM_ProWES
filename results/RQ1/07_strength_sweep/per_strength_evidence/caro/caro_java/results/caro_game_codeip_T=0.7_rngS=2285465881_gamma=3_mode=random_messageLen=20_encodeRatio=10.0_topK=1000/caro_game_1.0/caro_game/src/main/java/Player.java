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
     * @param symbol The symbol ('X' or 'O') assigned to this player
     */
    public Player(char symbol) {
        this.symbol = symbol;
    }

    /**
     * Makes a move for the player.
     * This method would typically interact with the game board to place a mark.
     * For this implementation, it just prints a message indicating the move.
     */
    public void makeMove() {
        System.out.println("Player " + symbol + " makes a move.");
        // In a full implementation, this would include logic to place a mark on the board
    }

    /**
     * Gets the symbol of this player.
     *
     * @return The symbol ('X' or 'O') of this player
     */
    public char getSymbol() {
        return symbol;
    }
}