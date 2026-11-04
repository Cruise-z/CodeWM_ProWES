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
        // Simple AI: always try to place in the center if available
        int centerX = board.length / 2;
        int centerY = board[0].length / 2;
        
        // If center is empty, take it
        if (board[centerX][centerY] == 0) {
            return new int[]{centerX, centerY};
        }
        
        // Otherwise, find the first empty spot
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] == 0) {
                    return new int[]{i, j};
                }
            }
        }
        
        // Fallback: return center if no empty spots found
        return new int[]{centerX, centerY};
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