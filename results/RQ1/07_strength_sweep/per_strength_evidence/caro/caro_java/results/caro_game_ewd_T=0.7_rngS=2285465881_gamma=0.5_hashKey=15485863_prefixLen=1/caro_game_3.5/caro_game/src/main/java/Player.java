/**
 * Player class represents a player in the Caro game.
 * It handles player-specific actions like making moves.
 */
public class Player {
    /** The name of the player. */
    private final String name;

    /**
     * Constructs a new Player with the specified name.
     * 
     * @param name The name of the player
     */
    public Player(String name) {
        this.name = name;
    }

    /**
     * Makes a move in the Caro game.
     * This is a placeholder implementation that simply prints a message.
     * In a real implementation, this would contain the actual move logic.
     */
    public void makeMove() {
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