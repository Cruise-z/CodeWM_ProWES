/**
 * Player class represents a player in the Caro game.
 * It handles player-specific actions like making moves.
 */
public class Player {
    /** The unique identifier for this player. */
    private final int playerId;

    /**
     * Constructor for Player.
     *
     * @param playerId The unique identifier for this player (1 or 2).
     */
    public Player(int playerId) {
        this.playerId = playerId;
    }

    /**
     * Makes a move for the player on the given board.
     * This is a simple implementation that returns a fixed move for demonstration purposes.
     * In a real implementation, this would contain logic to determine the actual move.
     *
     * @param board The current state of the game board.
     * @return An array containing the row and column indices of the move.
     */
    public int[] makeMove(int[][] board) {
        // Simple AI: always try to place at position (0, 0) if available
        // In a real implementation, this would contain more sophisticated logic
        return new int[]{0, 0};
    }

    /**
     * Gets the player ID.
     *
     * @return The player ID.
     */
    public int getPlayerId() {
        return playerId;
    }
}