/**
 * Player class represents a player in the Caro game.
 * It encapsulates player information and handles player actions.
 */
public class Player {
    /** The name of the player. */
    private final String name;

    /**
     * Constructs a new Player instance with the specified name.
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
     * In a real implementation, this would involve selecting a position on the board.
     * For now, it's a placeholder that simply prints a message.
     */
    public void makeMove() {
        System.out.println(name + " makes a move.");
    }
}