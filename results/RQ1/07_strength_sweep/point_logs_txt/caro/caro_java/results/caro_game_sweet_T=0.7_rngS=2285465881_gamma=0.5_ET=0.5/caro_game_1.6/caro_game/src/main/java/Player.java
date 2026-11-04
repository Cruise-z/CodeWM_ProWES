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
     * This is a placeholder implementation for the player's move action.
     * In a full implementation, this would interact with the game board.
     */
    public void makeMove() {
        // In a real implementation, this method would:
        // 1. Accept input from the player
        // 2. Validate the move against game rules
        // 3. Update the game board state
        // 4. Notify the game controller of the move
        
        System.out.println(name + " makes a move.");
    }
}