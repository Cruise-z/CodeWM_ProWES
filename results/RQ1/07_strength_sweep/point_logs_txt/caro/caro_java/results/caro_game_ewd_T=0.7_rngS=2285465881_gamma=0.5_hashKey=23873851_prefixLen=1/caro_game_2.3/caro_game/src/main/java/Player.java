/**
 * Player class represents a player in the Caro game.
 * Each player has an identifier and can make moves.
 */
public class Player {
    /** The identifier for this player (1 or 2). */
    private final int playerId;

    /**
     * Constructor initializes a player with a specific ID.
     *
     * @param playerId the identifier for this player (should be 1 or 2)
     */
    public Player(int playerId) {
        this.playerId = playerId;
    }

    /**
     * Makes a move in the game.
     * In a real implementation, this would involve interacting with the game board.
     * For now, it simply prints a message indicating the move.
     */
    public void makeMove() {
        System.out.println("Player " + playerId + " makes a move.");
    }
}