/**
 * Player class represents a player in the Caro game.
 * It handles player actions such as making moves.
 */
public class Player {
    /** The name of the player. */
    private final String name;

    /**
     * Constructor for Player.
     *
     * @param name the name of the player
     */
    public Player(String name) {
        this.name = name;
    }

    /**
     * Makes a move in the game.
     * This is a simplified implementation - in a real game,
     * this method would contain logic for placing a stone on the board.
     */
    public void makeMove() {
        System.out.println(name + " makes a move.");
        // In a more complete implementation, this would include:
        // - Validating the move position
        // - Updating the game board
        // - Checking for win conditions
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