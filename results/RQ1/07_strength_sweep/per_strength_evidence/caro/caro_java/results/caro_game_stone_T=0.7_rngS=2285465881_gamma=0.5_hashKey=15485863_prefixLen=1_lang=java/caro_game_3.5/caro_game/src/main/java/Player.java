/**
 * Player class represents a player in the Caro game.
 * It handles player-specific actions like making moves.
 */
public class Player {
    /** The name of the player. */
    private final String name;

    /**
     * Initializes a new player with the given name.
     *
     * @param name The name of the player
     */
    public Player(String name) {
        this.name = name;
    }

    /**
     * Makes a move in the game.
     * In a real implementation, this would contain logic for placing a stone.
     *
     * @return A string representation of the move made
     */
    public String makeMove() {
        // In a real implementation, this would contain move logic
        return name + " makes a move.";
    }

    /**
     * Gets the name of the player.
     *
     * @return The player's name
     */
    public String getName() {
        return name;
    }
}