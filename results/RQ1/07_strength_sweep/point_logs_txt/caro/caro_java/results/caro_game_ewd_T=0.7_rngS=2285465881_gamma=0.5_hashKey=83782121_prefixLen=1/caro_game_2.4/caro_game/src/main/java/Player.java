/**
 * Player class represents a player in the Caro game.
 * It handles player actions such as making moves.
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
     * This method currently just prints a message indicating the move.
     * In a full implementation, this would contain logic for placing a stone.
     *
     * @return A string representation of the move made.
     */
    public String makeMove() {
        System.out.println(name + " makes a move.");
        return name + " moved";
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