/**
 * Player class represents a player in the Caro game.
 * It handles player-specific actions like making moves.
 */
public class Player {
    /** Name of the player. */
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
     * Gets the name of the player.
     *
     * @return The name of the player.
     */
    public String getName() {
        return name;
    }

    /**
     * Makes a move for the player.
     * In a full implementation, this would involve selecting a position on the board.
     * For now, it just prints a message indicating the move.
     */
    public void makeMove() {
        System.out.println(name + " makes a move.");
    }
}