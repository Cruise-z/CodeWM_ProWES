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
        return name;
    }

    /**
     * Makes a move in the game.
     * This method simulates a player making a move.
     * In a real implementation, this would involve board state updates.
     */
    public void makeMove() {
        System.out.println(name + " makes a move.");
    }
}