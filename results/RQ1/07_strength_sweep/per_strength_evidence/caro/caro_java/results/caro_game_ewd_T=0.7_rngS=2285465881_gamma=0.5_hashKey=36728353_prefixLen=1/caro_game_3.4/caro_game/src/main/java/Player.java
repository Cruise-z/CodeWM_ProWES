/**
 * Player class represents a player in the Caro game.
 * It handles player actions such as making moves.
 */
public class Player {
    
    /** The name of the player. */
    private final String name;
    
    /**
     * Initializes a new player with the specified name.
     *
     * @param name The name of the player
     */
    public Player(String name) {
        this.name = name;
    }
    
    /**
     * Makes a move in the game.
     * In a real implementation, this would involve selecting a position on the board
     * and placing a stone.
     */
    public void makeMove() {
        System.out.println(name + " makes a move");
        // In a full implementation, this would contain logic to place a stone
        // on the board at a chosen position
    }
}