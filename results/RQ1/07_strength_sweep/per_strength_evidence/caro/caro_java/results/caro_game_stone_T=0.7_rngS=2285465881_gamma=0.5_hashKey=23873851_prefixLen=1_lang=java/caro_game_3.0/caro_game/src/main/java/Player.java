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
     * Makes a move in the Caro game.
     * In a full implementation, this would contain the logic for placing a stone.
     * For now, it just prints a message indicating the move was made.
     *
     * @return A string representation of the move made by the player.
     */
    public String makeMove() {
        // In a real implementation, this would contain logic to place a stone
        // on the board at a specified position
        System.out.println(name + " makes a move.");
        return name + " placed a stone";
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