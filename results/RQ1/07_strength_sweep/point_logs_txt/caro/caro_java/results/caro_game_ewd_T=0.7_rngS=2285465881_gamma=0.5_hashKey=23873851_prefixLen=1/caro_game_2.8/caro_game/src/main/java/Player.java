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
     * @param name the name of the player
     */
    public Player(String name) {
        this.name = name;
    }

    /**
     * Makes a move in the game.
     * This is a simplified implementation for demonstration purposes.
     */
    public void makeMove() {
        // In a full implementation, this would contain logic to determine
        // where the player wants to place their mark on the board
        System.out.println(name + " makes a move.");
    }

    /**
     * Gets the name of the player.
     *
     * @return the player's name
     */
    public String getName() {
        return name;
    }
}