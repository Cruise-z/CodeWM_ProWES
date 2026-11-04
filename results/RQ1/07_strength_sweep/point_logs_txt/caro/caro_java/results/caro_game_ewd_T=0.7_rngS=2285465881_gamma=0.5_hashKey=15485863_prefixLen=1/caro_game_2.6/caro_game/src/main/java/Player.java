/**
 * Player class represents a player in the Caro game.
 * It handles player-specific actions like making moves.
 */
public class Player {
    /** The unique identifier for this player. */
    private final int playerId;

    /**
     * Constructor to initialize a player with a specific ID.
     *
     * @param playerId The unique identifier for this player (1 or 2)
     */
    public Player(int playerId) {
        this.playerId = playerId;
    }

    /**
     * Makes a move on the game board.
     * This is a simple implementation that returns a fixed move for demonstration purposes.
     * In a real implementation, this would contain logic to determine the actual move.
     *
     * @param board The current state of the game board
     * @return An array containing the row and column indices of the move
     */
    public int[] makeMove(int[][] board) {
        // Simple AI: place at the first available spot
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] == 0) {
                    return new int[]{i, j};
                }
            }
        }
        // Return a default move if no empty spot found
        return new int[]{0, 0};
    }

    /**
     * Gets the player ID.
     *
     * @return The player ID
     */
    public int getPlayerId() {
        return playerId;
    }
}