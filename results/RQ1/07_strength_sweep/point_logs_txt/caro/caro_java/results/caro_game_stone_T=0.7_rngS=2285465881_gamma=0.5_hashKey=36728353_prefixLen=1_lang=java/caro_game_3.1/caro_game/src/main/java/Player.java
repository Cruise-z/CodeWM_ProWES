/**
 * Player class represents a player in the Caro game.
 * It handles player actions such as making moves.
 */
public class Player {
    
    /** The name of the player. */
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
     * In a real implementation, this method would contain the logic
     * for placing a stone on the board.
     * 
     * @return A string representation of the move made
     */
    public String makeMove() {
        return name + " makes a move";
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