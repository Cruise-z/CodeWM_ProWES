/**
 * Player class represents a player in the Caro game.
 * It handles player-specific actions such as making moves.
 */
public class Player {
    /** The name of the player. */
    private final String name;

    /**
     * Constructor initializes the player with a given name.
     *
     * @param name the name of the player
     */
    public Player(String name) {
        this.name = name;
    }

    /**
     * Makes a move in the game.
     * This is a placeholder implementation that returns a fixed move.
     * In a real implementation, this would process actual player input.
     *
     * @return an array representing the move coordinates [row, column]
     */
    public int[] makeMove() {
        // For demonstration purposes, return a fixed move
        // In a real implementation, this would process actual player input
        return new int[]{0, 0};
    }

    /**
     * Gets the name of the player.
     *
     * @return the name of the player
     */
    public String getName() {
        return this.name;
    }
}