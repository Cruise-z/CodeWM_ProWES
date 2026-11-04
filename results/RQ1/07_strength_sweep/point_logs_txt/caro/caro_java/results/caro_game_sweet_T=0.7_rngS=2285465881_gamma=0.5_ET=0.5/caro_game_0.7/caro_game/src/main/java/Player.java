/**
 * Player class represents a player in the Caro game.
 * It handles player actions such as making moves on the game board.
 */
public class Player {
    
    /** The name of the player. */
    private final String name;
    
    /** The symbol representing the player on the game board. */
    private final char symbol;

    /**
     * Constructor initializes a player with a name and game symbol.
     * 
     * @param name The name of the player.
     * @param symbol The symbol representing the player on the board.
     */
    public Player(String name, char symbol) {
        this.name = name;
        this.symbol = symbol;
    }

    /**
     * Default constructor creates a player with default name and symbol.
     */
    public Player() {
        this("Player", 'X');
    }

    /**
     * Makes a move on the game board at the specified position.
     * 
     * @param row The row index where the move is made.
     * @param col The column index where the move is made.
     * @return True if the move was successfully made, false otherwise.
     */
    public boolean makeMove(int row, int col) {
        // In a full implementation, this would interact with the game board
        // For now, we'll just simulate the action
        System.out.println(name + " makes a move at (" + row + ", " + col + ")");
        return true;
    }

    /**
     * Gets the name of the player.
     * 
     * @return The name of the player.
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the symbol of the player.
     * 
     * @return The symbol representing the player on the board.
     */
    public char getSymbol() {
        return symbol;
    }
}