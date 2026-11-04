/**
 * Player class represents a player in the Caro game.
 * Each player has an identifier and can make moves on the game board.
 */
public class Player {
    /** The unique identifier for this player. */
    private final int playerId;

    /**
     * Constructor initializes a player with a given ID.
     *
     * @param playerId the unique identifier for this player (typically 1 or 2)
     */
    public Player(int playerId) {
        this.playerId = playerId;
    }

    /**
     * Makes a move for this player at the specified position.
     * In a real implementation, this would interact with the game board.
     *
     * @param row the row coordinate where the move is made
     * @param col the column coordinate where the move is made
     * @return true if the move was successfully made, false otherwise
     */
    public boolean makeMove(int row, int col) {
        // In a full implementation, this would validate the move,
        // update the game board, and return whether the move was valid
        System.out.println("Player " + playerId + " makes a move at (" + row + ", " + col + ")");
        return true;
    }

    /**
     * Gets the player ID.
     *
     * @return the player's unique identifier
     */
    public int getPlayerId() {
        return playerId;
    }
}