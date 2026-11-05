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
     * This method would typically contain the logic for placing a stone on the board.
     * 
     * @return A string representation of the move made by the player.
     */
    public String makeMove() {
        // In a real implementation, this would contain logic for placing a stone
        // on the game board at a valid position.
        return name + " makes a move.";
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