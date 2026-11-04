/**
 * Player class represents a player in the Caro game.
 * It handles player-specific actions like making moves.
 */
public class Player {
    /** The unique identifier for this player. */
    private final int playerId;

    /**
     * Constructs a new Player with the specified player ID.
     *
     * @param playerId The unique identifier for this player (1 or 2)
     */
    public Player(int playerId) {
        this.playerId = playerId;
    }

    /**
     * Makes a move on the game board.
     * This is a simple implementation that returns a fixed move.
     * In a real implementation, this would contain logic to determine
     * the actual move based on the board state.
     *
     * @param board The current state of the game board
     * @return An array containing the row and column indices of the move
     */
    public int[] makeMove(int[][] board) {
        // Simple AI: place at the first available position
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                if (board[row][col] == 0) {
                    return new int[]{row, col};
                }
            }
        }
        // Return a default move if no empty position is found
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