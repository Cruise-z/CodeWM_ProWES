/**
 * Player class represents a player in the Caro game.
 * It encapsulates player-specific data and actions.
 */
public class Player {
    /** The name of the player. */
    private final String name;
    
    /** The symbol used by the player on the board. */
    private final char symbol;

    /**
     * Constructor for Player.
     * 
     * @param name the name of the player
     * @param symbol the symbol representing the player on the board
     */
    public Player(String name, char symbol) {
        this.name = name;
        this.symbol = symbol;
    }
    
    /**
     * Default constructor for Player with default values.
     * Creates a player with name "Player" and symbol 'X'.
     */
    public Player() {
        this("Player", 'X');
    }

    /**
     * Makes a move for the player.
     * In a real implementation, this would involve interacting with the game board.
     * 
     * @param row the row position where the move is made
     * @param col the column position where the move is made
     * @return true if the move was successfully made, false otherwise
     */
    public boolean makeMove(int row, int col) {
        // In a more complete implementation, this would validate the move
        // and update the game board accordingly
        System.out.println(name + " makes a move at (" + row + ", " + col + ")");
        return true;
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
}