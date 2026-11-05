/**
 * Player class represents a player in the Caro game.
 * It encapsulates player-specific data and actions.
 */
public class Player {
    /** The unique identifier for this player. */
    private final int playerId;
    
    /**
     * Constructs a new Player with the specified player ID.
     *
     * @param playerId the unique identifier for this player (1 or 2)
     */
    public Player(int playerId) {
        this.playerId = playerId;
    }
    
    /**
     * Makes a move in the game at the specified coordinates.
     * This method represents the player's action in the game.
     *
     * @param row the row coordinate where the move is made
     * @param col the column coordinate where the move is made
     * @return true if the move was successfully made, false otherwise
     */
    public boolean makeMove(int row, int col) {
        // In a real implementation, this would involve more complex logic
        // such as checking if the position is valid and available
        // For now, we'll assume the move is always valid for demonstration purposes
        
        System.out.println("Player " + playerId + " makes a move at (" + row + ", " + col + ")");
        return true;
    }
}