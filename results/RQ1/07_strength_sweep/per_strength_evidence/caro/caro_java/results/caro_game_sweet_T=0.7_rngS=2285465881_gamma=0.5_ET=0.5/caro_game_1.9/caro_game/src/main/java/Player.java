/**
 * Player class represents a player in the Caro game.
 * It handles player-specific actions such as making moves.
 */
public class Player {
    /** The name of the player. */
    private final String name;

    /**
     * Constructs a new Player with the specified name.
     *
     * @param name the name of the player
     */
    public Player(String name) {
        this.name = name;
    }

    /**
     * Makes a move in the game.
     * This method would contain the logic for a player to place a stone on the board.
     * For now, it's a placeholder that simply prints a message.
     *
     * @return a string representation of the move made
     */
    public String makeMove() {
        System.out.println(name + " makes a move.");
        return name + " moved";
    }

    /**
     * Gets the name of the player.
     *
     * @return the name of the player
     */
    public String getName() {
        return name;
    }
}