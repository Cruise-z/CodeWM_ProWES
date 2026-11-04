/**
 * Player class represents a player in the Caro game.
 * It handles player actions such as making moves.
 */
public class Player {
    /** The name of the player. */
    private final String name;
    
    /** The symbol used by the player on the board. */
    private final char symbol;

    /**
     * Constructs a new Player with the specified name and symbol.
     *
     * @param name the name of the player
     * @param symbol the symbol representing the player on the board
     */
    public Player(String name, char symbol) {
        this.name = name;
        this.symbol = symbol;
    }

    /**
     * Default constructor for Player.
     * Creates a player with default name "Player" and symbol 'X'.
     */
    public Player() {
        this("Player", 'X');
    }

    /**
     * Gets the name of the player.
     *
     * @return the name of the player
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the symbol of the player.
     *
     * @return the symbol of the player
     */
    public char getSymbol() {
        return symbol;
    }

    /**
     * Makes a move for the player at the specified position.
     * This method currently only prints a message about the move.
     * In a full implementation, this would update the game board.
     *
     * @param row the row position where the move is made
     * @param col the column position where the move is made
     */
    public void makeMove(int row, int col) {
        System.out.println(name + " makes a move at (" + row + ", " + col + ")");
    }
}