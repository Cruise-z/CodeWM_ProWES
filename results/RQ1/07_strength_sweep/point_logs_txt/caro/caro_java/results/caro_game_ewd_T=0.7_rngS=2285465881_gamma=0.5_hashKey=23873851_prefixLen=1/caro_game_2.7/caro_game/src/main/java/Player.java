/**
 * Player class represents a player in the Caro game.
 * It handles player-specific actions such as making moves.
 */
public class Player {
    /** The player ID, used to distinguish between players. */
    private final int playerId;

    /**
     * Constructor initializes a player with a given ID.
     *
     * @param playerId the unique identifier for this player
     */
    public Player(int playerId) {
        this.playerId = playerId;
    }

    /**
     * Makes a move in the game.
     * In a more complete implementation, this would contain logic
     * for selecting a position on the board.
     */
    public void makeMove() {
        // In a real implementation, this might involve:
        // - Selecting a position on the board
        // - Validating that position is available
        // - Updating the game state
        System.out.println("Player " + playerId + " makes a move.");
    }
}