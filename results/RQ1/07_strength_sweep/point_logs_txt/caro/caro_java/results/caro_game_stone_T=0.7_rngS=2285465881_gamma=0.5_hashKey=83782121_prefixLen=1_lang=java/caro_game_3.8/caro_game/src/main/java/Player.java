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
     * @param name The name of the player.
     */
    public Player(String name) {
        this.name = name;
    }

    /**
     * Makes a move in the game.
     * This method would typically contain the logic for placing a piece on the board.
     *
     * @return A string representation of the move made.
     */
    public String makeMove() {
        // In a full implementation, this would contain logic for making a move
        // For now, we'll just return a simple string indicating the move
        return name + " makes a move";
    }

    /**
     * Gets the name of the player.
     *
     * @return The name of the player.
     */
    public String getName() {
        return name;
    }
}