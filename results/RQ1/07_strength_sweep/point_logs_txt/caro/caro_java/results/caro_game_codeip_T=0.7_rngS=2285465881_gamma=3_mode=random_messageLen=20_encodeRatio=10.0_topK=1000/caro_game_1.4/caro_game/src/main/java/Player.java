/**
 * Player class represents a player in the Caro game.
 * It handles player actions such as making moves.
 */
public class Player {
    /** The name of the player. */
    private final String name;

    /**
     * Constructor initializes the player with a given name.
     *
     * @param name The name of the player
     */
    public Player(String name) {
        this.name = name;
    }

    /**
     * Makes a move in the game.
     * In a real implementation, this would involve getting input from the player.
     * For this example, we'll return a fixed move for demonstration purposes.
     *
     * @return An array representing the move coordinates [row, column]
     */
    public int[] makeMove() {
        // In a real implementation, this would involve getting input from the player
        // For now, we'll return a sample move
        return new int[]{0, 0};
    }

    /**
     * Gets the name of the player.
     *
     * @return The name of the player
     */
    public String getName() {
        return this.name;
    }
}