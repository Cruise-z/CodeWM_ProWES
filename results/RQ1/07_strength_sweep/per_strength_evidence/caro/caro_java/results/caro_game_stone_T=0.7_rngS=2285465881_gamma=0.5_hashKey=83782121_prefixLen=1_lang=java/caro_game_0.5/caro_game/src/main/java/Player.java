/**
 * Player class represents a player in the Caro game.
 * It handles player actions such as making moves.
 */
public class Player {
    
    /** The player's unique identifier. */
    private final int playerId;
    
    /** The player's symbol used on the game board. */
    private final char symbol;

    /**
     * Constructor initializes a player with a unique ID and symbol.
     * 
     * @param playerId The unique identifier for this player.
     * @param symbol The symbol representing this player on the game board.
     */
    public Player(int playerId, char symbol) {
        this.playerId = playerId;
        this.symbol = symbol;
    }

    /**
     * Default constructor creates a player with default values.
     */
    public Player() {
        this(1, 'X');
    }

    /**
     * Makes a move on the game board at the specified position.
     * 
     * @param row The row index where the move is made.
     * @param col The column index where the move is made.
     * @return True if the move was successfully made, false otherwise.
     */
    public boolean makeMove(int row, int col) {
        // In a full implementation, this would involve checking if the move is valid
        // and updating the game board accordingly
        System.out.println("Player " + playerId + " makes a move at (" + row + ", " + col + ")");
        return true;
    }

    /**
     * Gets the player's unique identifier.
     * 
     * @return The player's ID.
     */
    public int getPlayerId() {
        return playerId;
    }

    /**
     * Gets the player's symbol.
     * 
     * @return The player's symbol.
     */
    public char getSymbol() {
        return symbol;
    }
}