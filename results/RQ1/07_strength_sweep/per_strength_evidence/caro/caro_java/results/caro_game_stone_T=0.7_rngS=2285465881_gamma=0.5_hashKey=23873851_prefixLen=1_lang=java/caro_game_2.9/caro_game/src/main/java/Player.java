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
     * In a full implementation, this would involve selecting a position on the board.
     * For now, it just prints a message indicating the move was made.
     *
     * @return A string representation of the move made by the player.
     */
    public String makeMove() {
        // In a full implementation, this would contain logic to select a position
        // and validate it against the current game state
        System.out.println(name + " makes a move");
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