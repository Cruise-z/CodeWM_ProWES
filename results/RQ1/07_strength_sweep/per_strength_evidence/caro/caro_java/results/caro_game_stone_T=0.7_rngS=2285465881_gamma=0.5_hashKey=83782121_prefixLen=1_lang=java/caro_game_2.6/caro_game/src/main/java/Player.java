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
     * This method would contain the logic for a player to make a move,
     * such as placing a stone on the board.
     *
     * @return A string representation of the move made.
     */
    public String makeMove() {
        // In a real implementation, this might involve board coordinates or other game-specific logic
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