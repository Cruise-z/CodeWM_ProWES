/**
 * Player class represents a player in the Caro game.
 * It handles player-specific actions such as making moves.
 */
public class Player {
    /** The player ID, either 1 or 2. */
    private final int playerId;

    /**
     * Constructor initializes a player with a specific ID.
     *
     * @param playerId the ID of the player (1 or 2)
     */
    public Player(int playerId) {
        this.playerId = playerId;
    }

    /**
     * Makes a move in the Caro game.
     * In a simplified implementation, this method just returns a sample move.
     * A real implementation would contain logic to select an actual move.
     *
     * @return an array representing the move coordinates [row, column]
     */
    public int[] makeMove() {
        // In a real implementation, this would contain logic to select a valid move
        // For now, returning a default move for demonstration
        return new int[]{0, 0};
    }

    /**
     * Gets the player ID.
     *
     * @return the player ID
     */
    public int getPlayerId() {
        return playerId;
    }
}