/**
 * Player class represents a player in the Caro game.
 * It encapsulates player information and handles player actions.
 */
public class Player {
    /** The name of the player. */
    private final String name;
    
    /** The symbol used by the player on the game board. */
    private final char symbol;

    /**
     * Constructor to create a new player with a given name and symbol.
     *
     * @param name The name of the player
     * @param symbol The symbol representing the player on the board
     */
    public Player(String name, char symbol) {
        this.name = name;
        this.symbol = symbol;
    }

    /**
     * Constructor to create a new player with a default symbol 'X'.
     *
     * @param name The name of the player
     */
    public Player(String name) {
        this(name, 'X');
    }

    /**
     * Gets the name of the player.
     *
     * @return The player's name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the symbol used by the player.
     *
     * @return The player's symbol
     */
    public char getSymbol() {
        return symbol;
    }

    /**
     * Makes a move for the player at the specified coordinates.
     * This method is a placeholder for actual move logic.
     *
     * @param row The row coordinate where the move is made
     * @param col The column coordinate where the move is made
     * @return true if the move was successfully made, false otherwise
     */
    public boolean makeMove(int row, int col) {
        // In a full implementation, this would contain logic to place a piece
        // on the board at the specified position
        System.out.println(name + " makes a move at (" + row + ", " + col + ")");
        return true;
    }
}