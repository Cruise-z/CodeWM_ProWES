/**
 * Player class represents a player in the Caro game.
 * It handles player actions such as making moves.
 */
public class Player {
    /** The ID of the player (1 or 2). */
    private final int playerId;

    /**
     * Constructor for Player.
     *
     * @param playerId The ID of the player (1 or 2)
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
     * @return An array containing the row and column of the move [row, col]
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
        // Return a default move if no empty position found
        return new int[]{0, 0};
    }

    /**
     * Gets the player ID.
     *
     * @return The player ID (1 or 2)
     */
    public int getPlayerId() {
        return playerId;
    }
}