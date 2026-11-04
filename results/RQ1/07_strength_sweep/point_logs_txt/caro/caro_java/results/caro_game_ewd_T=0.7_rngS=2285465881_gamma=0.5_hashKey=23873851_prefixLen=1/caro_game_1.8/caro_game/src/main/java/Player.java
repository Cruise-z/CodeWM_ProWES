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
     * @param name the name of the player
     */
    public Player(String name) {
        this.name = name;
    }

    /**
     * Gets the name of the player.
     *
     * @return the player's name
     */
    public String getName() {
        return name;
    }

    /**
     * Makes a move in the game.
     * In a real implementation, this would involve interacting with the game board.
     * For now, it's a placeholder that simply prints a message.
     */
    public void makeMove() {
        // In a full implementation, this would contain logic to place a mark on the board
        System.out.println(name + " makes a move");
    }
}