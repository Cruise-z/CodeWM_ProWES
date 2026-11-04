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
     * @param playerId The unique identifier for this player (1 or 2)
     */
    public Player(int playerId) {
        this.playerId = playerId;
    }

    /**
     * Makes a move in the game.
     * In a real implementation, this would involve interacting with the game board.
     * For this exercise, it simply prints a message indicating the move.
     */
    public void makeMove() {
        System.out.println("Player " + playerId + " makes a move");
    }
}