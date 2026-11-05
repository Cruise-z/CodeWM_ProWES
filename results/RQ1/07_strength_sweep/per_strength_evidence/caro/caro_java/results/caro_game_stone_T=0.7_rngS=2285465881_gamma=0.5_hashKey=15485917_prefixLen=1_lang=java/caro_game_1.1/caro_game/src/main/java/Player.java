/**
 * Player class represents a player in the Caro game.
 * It handles player-specific actions like making moves.
 */
public class Player {
    /** The player number (1 or 2) */
    private final int playerNumber;
    
    /**
     * Constructor for Player class.
     * 
     * @param playerNumber The number representing this player (1 or 2)
     */
    public Player(int playerNumber) {
        this.playerNumber = playerNumber;
    }
    
    /**
     * Makes a move at the specified position.
     * In a real implementation, this would update the game board.
     * 
     * @param row The row coordinate where the move is made
     * @param col The column coordinate where the move is made
     */
    public void makeMove(int row, int col) {
        // In a real implementation, this would place a mark on the board
        // For now, we'll just print a message
        System.out.println("Player " + playerNumber + " makes a move at (" + row + ", " + col + ")");
    }
}