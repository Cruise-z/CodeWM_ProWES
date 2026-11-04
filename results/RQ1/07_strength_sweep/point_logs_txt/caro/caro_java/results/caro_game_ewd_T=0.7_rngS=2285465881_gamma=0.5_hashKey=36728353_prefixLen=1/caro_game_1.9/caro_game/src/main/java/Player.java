/**
 * Player class represents a player in the Caro game.
 * Each player has an identifier and can make moves on the game board.
 */
public class Player {
    /** The unique identifier for this player. */
    private final int playerId;

    /**
     * Constructor for Player class.
     *
     * @param playerId The unique identifier for this player (1 or 2).
     */
    public Player(int playerId) {
        this.playerId = playerId;
    }

    /**
     * Makes a move in the game.
     * This method simulates a player making a move on the board.
     * In a full implementation, this would include coordinates and board state.
     */
    public void makeMove() {
        System.out.println("Player " + playerId + " makes a move");
    }
}