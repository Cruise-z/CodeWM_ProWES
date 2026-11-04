/**
 * Player class represents a player in the Caro game.
 * It handles player-specific actions like making moves.
 */
public class Player {
    /** Name of the player. */
    private final String name;

    /**
     * Constructor for Player class.
     *
     * @param name The name of the player
     */
    public Player(String name) {
        this.name = name;
    }

    /**
     * Makes a move in the Caro game.
     * This is a placeholder method that would contain actual move logic.
     * In a real implementation, this might involve:
     * - Validating the move against game rules
     * - Updating the game board
     * - Checking for win conditions
     */
    public void makeMove() {
        // Placeholder for actual move implementation
        System.out.println(name + " makes a move.");
    }

    /**
     * Gets the name of the player.
     *
     * @return The name of the player
     */
    public String getName() {
        return name;
    }
}