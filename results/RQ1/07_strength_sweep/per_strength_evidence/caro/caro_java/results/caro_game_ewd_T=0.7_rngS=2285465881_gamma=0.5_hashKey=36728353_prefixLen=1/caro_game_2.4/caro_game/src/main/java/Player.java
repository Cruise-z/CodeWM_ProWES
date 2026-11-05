/**
 * Player class represents a player in the Caro game.
 * It encapsulates player information and handles player actions.
 */
public class Player {
    /** The name of the player. */
    private final String name;

    /**
     * Constructor for Player that initializes the player with a name.
     *
     * @param name The name of the player
     */
    public Player(String name) {
        this.name = name;
    }

    /**
     * Gets the name of the player.
     *
     * @return The name of the player
     */
    public String getName() {
        return name;
    }

    /**
     * Makes a move in the game.
     * In a real implementation, this would involve processing the move
     * and updating the game state accordingly.
     *
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     */
    public void makeMove(int row, int col) {
        // In a real implementation, this method would process the move
        // For now, we simply print a message indicating the move
        System.out.println(name + " makes a move at (" + row + ", " + col + ")");
    }
}