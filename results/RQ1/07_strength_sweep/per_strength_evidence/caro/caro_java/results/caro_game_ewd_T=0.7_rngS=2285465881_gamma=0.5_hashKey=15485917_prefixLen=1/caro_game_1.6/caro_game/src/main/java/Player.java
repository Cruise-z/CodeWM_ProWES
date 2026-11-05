/**
 * Player class represents a player in the Caro game.
 * This class handles player-specific actions like making moves.
 */
public class Player {
    /** The unique identifier for this player. */
    private final int playerId;

    /**
     * Constructor for the Player class.
     *
     * @param playerId The unique identifier for this player (1 or 2).
     */
    public Player(int playerId) {
        this.playerId = playerId;
    }

    /**
     * Makes a move at the specified position on the game board.
     * This method represents the player's action in the game.
     *
     * @param row The row coordinate where the move is made.
     * @param col The column coordinate where the move is made.
     */
    public void makeMove(int row, int col) {
        // In a more complete implementation, this would interact with the game board
        // For now, we'll just print the move information
        System.out.println("Player " + playerId + " makes a move at (" + row + ", " + col + ")");
    }
}