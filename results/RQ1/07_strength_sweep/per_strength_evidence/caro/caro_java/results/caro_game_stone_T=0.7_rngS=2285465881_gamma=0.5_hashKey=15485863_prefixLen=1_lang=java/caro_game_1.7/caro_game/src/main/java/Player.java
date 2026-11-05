/**
 * Player class represents a player in the Caro game.
 * It handles player actions such as making moves.
 */
public class Player {
    /** The ID of the player (1 or 2). */
    private final int playerId;

    /**
     * Constructor for Player class.
     *
     * @param playerId The ID of the player (1 or 2)
     */
    public Player(int playerId) {
        this.playerId = playerId;
    }

    /**
     * Gets the player ID.
     *
     * @return The player ID
     */
    public int getPlayerId() {
        return playerId;
    }

    /**
     * Makes a move for the player.
     * This is a simple implementation that returns a fixed move for demonstration.
     * In a real implementation, this would contain logic to determine the actual move.
     *
     * @param board The current game board
     * @return An array containing the row and column of the move
     */
    public int[] makeMove(int[][] board) {
        // Simple implementation: always return the first empty position
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] == 0) {
                    return new int[]{i, j};
                }
            }
        }
        // Return a default move if no empty position is found
        return new int[]{0, 0};
    }
}