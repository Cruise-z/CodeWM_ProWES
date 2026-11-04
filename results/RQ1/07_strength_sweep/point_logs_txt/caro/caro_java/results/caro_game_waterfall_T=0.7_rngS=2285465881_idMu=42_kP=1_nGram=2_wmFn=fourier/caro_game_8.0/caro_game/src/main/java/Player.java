/**
 * Player class represents a player in the Caro game.
 * It handles player-specific actions like making moves.
 */
public class Player {
    
    /** The unique identifier for the player. */
    private final int playerId;
    
    /**
     * Constructs a new Player with the specified player ID.
     * 
     * @param playerId the unique identifier for this player
     */
    public Player(int playerId) {
        this.playerId = playerId;
    }
    
    /**
     * Makes a move in the Caro game.
     * This method currently just prints a message indicating the move.
     * In a more complete implementation, this would contain the logic
     * for placing a stone on the board.
     * 
     * @param row the row position where the move is made
     * @param col the column position where the move is made
     */
    public void makeMove(int row, int col) {
        System.out.println("Player " + this.playerId + " makes a move at (" + row + ", " + col + ")");
    }
}