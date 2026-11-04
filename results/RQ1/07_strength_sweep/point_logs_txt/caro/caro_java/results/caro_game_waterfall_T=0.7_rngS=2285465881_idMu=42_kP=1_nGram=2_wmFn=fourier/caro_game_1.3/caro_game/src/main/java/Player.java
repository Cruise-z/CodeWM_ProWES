/**
 * Player class represents a player in the Caro game.
 * It handles player actions such as making moves.
 */
public class Player {
    /** The name of the player. */
    private final String name;
    
    /** The symbol representing the player on the board. */
    private final char symbol;

    /**
     * Constructor for Player.
     * 
     * @param name The name of the player.
     * @param symbol The symbol representing the player on the board.
     */
    public Player(String name, char symbol) {
        this.name = name;
        this.symbol = symbol;
    }

    /**
     * Default constructor for Player with default name and symbol.
     */
    public Player() {
        this("Player", 'X');
    }

    /**
     * Makes a move for the player at the specified position.
     * 
     * @param row The row index where the move is made.
     * @param col The column index where the move is made.
     */
    public void makeMove(int row, int col) {
        // In a real implementation, this would involve updating the game board
        // For now, we'll just print the move information
        System.out.println(name + " makes a move at (" + row + ", " + col + ") with symbol '" + symbol + "'");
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
     * @return The symbol of the player.
     */
    public char getSymbol() {
        return symbol;
    }
}