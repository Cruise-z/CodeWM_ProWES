/**
 * Player class represents a player in the Caro game.
 * It handles player actions such as making moves.
 */
public class Player {
    
    /** The name of the player. */
    private final String name;
    
    /**
     * Initializes a new Player instance with the specified name.
     *
     * @param name The name of the player
     */
    public Player(String name) {
        this.name = name;
    }
    
    /**
     * Makes a move in the game.
     * This method represents the action of placing a stone on the board.
     *
     * @return A string representation of the move made by the player
     */
    public String makeMove() {
        return name + " makes a move";
    }
}