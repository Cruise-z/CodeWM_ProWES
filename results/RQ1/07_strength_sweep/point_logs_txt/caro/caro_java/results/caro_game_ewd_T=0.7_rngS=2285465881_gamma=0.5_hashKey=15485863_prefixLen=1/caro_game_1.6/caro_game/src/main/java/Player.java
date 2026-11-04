/**
 * Player class represents a player in the Caro game.
 * It handles player-specific actions like making moves.
 */
public class Player {
    /** The player number (1 or 2) identifying this player. */
    private final int playerNumber;

    /**
     * Constructor for Player.
     *
     * @param playerNumber The number identifying the player (1 or 2)
     */
    public Player(int playerNumber) {
        this.playerNumber = playerNumber;
    }

    /**
     * Makes a move at the specified position.
     * This method represents the player's action in the game.
     *
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     * @return true if the move was successfully made, false otherwise
     */
    public boolean makeMove(int row, int col) {
        // In a real implementation, this would involve:
        // 1. Validating the move coordinates
        // 2. Updating the game board state
        // 3. Checking for win conditions
        // For now, we'll just return true to indicate the move was attempted
        
        System.out.println("Player " + playerNumber + " makes a move at (" + row + ", " + col + ")");
        return true;
    }

    /**
     * Gets the player number.
     *
     * @return The player number (1 or 2)
     */
    public int getPlayerNumber() {
        return playerNumber;
    }
}