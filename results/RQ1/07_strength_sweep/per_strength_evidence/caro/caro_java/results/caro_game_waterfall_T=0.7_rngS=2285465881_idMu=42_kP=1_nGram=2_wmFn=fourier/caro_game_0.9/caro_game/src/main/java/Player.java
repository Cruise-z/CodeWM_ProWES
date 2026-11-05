/**
 * Player class represents a player in the Caro game.
 * It handles player-specific actions like making moves.
 */
public class Player {
    /** The name of the player. */
    private final String name;

    /**
     * Constructor initializes a player with a given name.
     *
     * @param name The name of the player
     */
    public Player(String name) {
        this.name = name;
    }

    /**
     * Makes a move in the game.
     * This is a placeholder implementation for the player action.
     *
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     * @return true if the move was successfully made, false otherwise
     */
    public boolean makeMove(int row, int col) {
        // In a real implementation, this would contain the logic for making a move
        // For now, we'll just print a message indicating the move was made
        System.out.println(name + " makes a move at (" + row + ", " + col + ")");
        return true;
    }
}