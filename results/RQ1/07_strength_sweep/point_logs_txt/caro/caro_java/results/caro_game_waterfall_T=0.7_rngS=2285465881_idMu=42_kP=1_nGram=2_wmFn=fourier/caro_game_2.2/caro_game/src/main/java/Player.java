/**
 * Player class represents a player in the Caro game.
 * It handles player-specific actions like making moves.
 */
public class Player {
    /** The name of the player. */
    private final String name;

    /**
     * Constructor for Player.
     *
     * @param name the name of the player
     */
    public Player(String name) {
        this.name = name;
    }

    /**
     * Makes a move for the player at the specified coordinates.
     * In a real implementation, this might involve validating the move
     * against the current game board state and updating it.
     *
     * @param row the row coordinate of the move
     * @param col the column coordinate of the move
     * @return true if the move was successfully made, false otherwise
     */
    public boolean makeMove(int row, int col) {
        // In a more complex implementation, this would validate the move
        // against the current game board and update it
        System.out.println(name + " makes a move at (" + row + ", " + col + ")");
        return true;
    }

    /**
     * Gets the name of the player.
     *
     * @return the name of the player
     */
    public String getName() {
        return name;
    }
}