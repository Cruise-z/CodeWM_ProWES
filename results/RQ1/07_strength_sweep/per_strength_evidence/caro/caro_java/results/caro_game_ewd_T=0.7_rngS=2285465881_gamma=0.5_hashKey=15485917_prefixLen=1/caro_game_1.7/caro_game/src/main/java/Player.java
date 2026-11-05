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
     * @param playerId the unique identifier for this player
     */
    public Player(int playerId) {
        this.playerId = playerId;
    }
    
    /**
     * Makes a move at the specified coordinates.
     * This method represents the player's action in the game.
     * 
     * @param row the row coordinate where the move is made
     * @param col the column coordinate where the move is made
     */
    public void makeMove(int row, int col) {
        // In a full implementation, this would store the move
        // For now, we'll just print the action
        System.out.println("Player " + playerId + " makes a move at (" + row + ", " + col + ")");
    }
}