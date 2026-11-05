/**
 * Player class represents a player in the Caro game.
 * It handles player-specific actions such as making moves.
 */
public class Player {
    
    /** The name of the player. */
    private final String name;
    
    /**
     * Constructs a new Player instance with the specified name.
     * 
     * @param name The name of the player
     */
    public Player(String name) {
        this.name = name;
    }
    
    /**
     * Makes a move in the game.
     * This method simulates a player making a move.
     */
    public void makeMove() {
        System.out.println(name + " makes a move.");
        // In a more complex implementation, this would contain logic
        // for recording the move on the game board
    }
}