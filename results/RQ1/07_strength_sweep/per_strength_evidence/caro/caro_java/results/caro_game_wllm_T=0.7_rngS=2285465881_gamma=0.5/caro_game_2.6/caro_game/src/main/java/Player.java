/**
 * Player class represents a player in the Caro game.
 * This class encapsulates player-specific data and actions.
 */
public class Player {
    /** The name of the player. */
    private final String name;
    
    /** The symbol representing the player on the board. */
    private final char symbol;

    /**
     * Constructs a new Player with the specified name and symbol.
     *
     * @param name  The name of the player
     * @param symbol The symbol representing the player on the board
     */
    public Player(String name, char symbol) {
        this.name = name;
        this.symbol = symbol;
    }

    /**
     * Constructs a new Player with the specified name.
     * Default symbol is 'X'.
     *
     * @param name The name of the player
     */
    public Player(String name) {
        this(name, 'X');
    }

    /**
     * Gets the name of the player.
     *
     * @return The name of the player
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the symbol of the player.
     *
     * @return The symbol of the player
     */
    public char getSymbol() {
        return symbol;
    }

    /**
     * Makes a move on the board at the specified position.
     * This method would typically interact with the game board,
     * but for now it just prints a message.
     *
     * @param row The row index where the move is made
     * @param col The column index where the move is made
     * @return true if the move was successfully made, false otherwise
     */
    public boolean makeMove(int row, int col) {
        System.out.println(name + " makes a move at (" + row + ", " + col + ")");
        return true;
    }
}