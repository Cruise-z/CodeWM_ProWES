/**
 * Player class represents a player in the Caro game.
 * It handles player-specific actions such as making moves.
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
     * In a real implementation, this would contain logic to place a stone on the board.
     *
     * @return A string representation of the move made.
     */
    public String makeMove() {
        // In a real implementation, this would contain the logic to make a move
        // For now, we'll just return a simple string indicating the move
        return name + " makes a move.";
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