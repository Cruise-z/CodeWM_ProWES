/**
 * Player class represents a player in the Caro game.
 * It handles player-specific actions like making moves.
 */
public class Player {
    
    /** The player identifier (1 or 2). */
    private final int playerId;
    
    /** Count of moves made by this player. */
    private int movesCount;
    
    /**
     * Constructor initializes a player with a specific ID.
     * 
     * @param playerId The identifier for the player (1 or 2)
     */
    public Player(int playerId) {
        this.playerId = playerId;
        this.movesCount = 0;
    }
    
    /**
     * Makes a move for the player at the specified position.
     * 
     * @param row The row position where the move is made
     * @param col The column position where the move is made
     * @return true if the move was successfully made, false otherwise
     */
    public boolean makeMove(int row, int col) {
        // In a real implementation, this would involve more complex logic
        // For now, we simply increment the move count
        this.movesCount++;
        System.out.println("Player " + playerId + " made a move at (" + row + ", " + col + ")");
        return true;
    }
    
    /**
     * Gets the number of moves made by this player.
     * 
     * @return The count of moves made
     */
    public int getMovesCount() {
        return movesCount;
    }
    
    /**
     * Gets the player ID.
     * 
     * @return The player identifier
     */
    public int getPlayerId() {
        return playerId;
    }
}