/**
 * Player class represents a player in the Caro game.
 * This class handles player-specific actions like making moves.
 */
public class Player {
    /** The unique identifier for this player. */
    private final int playerId;
    
    /**
     * Constructor for Player class.
     * 
     * @param playerId the unique identifier for this player
     */
    public Player(int playerId) {
        this.playerId = playerId;
    }
    
    /**
     * Makes a move at the specified coordinates.
     * This method simulates a player making a move on the game board.
     * 
     * @param row the row coordinate where the move is made
     * @param col the column coordinate where the move is made
     */
    public void makeMove(int row, int col) {
        System.out.println("Player " + playerId + " makes a move at (" + row + ", " + col + ")");
    }
}