/**
 * Player class represents a player in the Caro game.
 * It encapsulates player-specific data and actions.
 */
public class Player {
    /** The unique identifier for the player. */
    private final int playerId;
    
    /**
     * Constructor for the Player class.
     * 
     * @param playerId The unique identifier for this player (1 or 2)
     */
    public Player(int playerId) {
        this.playerId = playerId;
    }
    
    /**
     * Makes a move in the game.
     * This method simulates a player making a move on the board.
     */
    public void makeMove() {
        System.out.println("Player " + playerId + " makes a move.");
    }
}