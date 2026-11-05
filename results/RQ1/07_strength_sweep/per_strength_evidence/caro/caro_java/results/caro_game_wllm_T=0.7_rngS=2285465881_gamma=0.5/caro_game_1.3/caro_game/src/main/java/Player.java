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
     * @param name The name of the player.
     */
    public Player(String name) {
        this.name = name;
    }

    /**
     * Gets the name of the player.
     *
     * @return The name of the player.
     */
    public String getName() {
        return this.name;
    }

    /**
     * Makes a move in the game.
     * This is a placeholder implementation that simply prints a message.
     * In a full implementation, this would contain logic for placing a stone
     * on the board according to the game rules.
     */
    public void makeMove() {
        System.out.println(this.name + " makes a move.");
    }
}