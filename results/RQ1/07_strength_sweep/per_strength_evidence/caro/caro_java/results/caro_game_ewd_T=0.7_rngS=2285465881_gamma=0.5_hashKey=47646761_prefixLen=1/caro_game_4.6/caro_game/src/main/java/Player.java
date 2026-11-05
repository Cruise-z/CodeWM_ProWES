/**
 * Player class represents a player in the Caro game.
 * It handles player actions such as making moves.
 */
public class Player {
    
    /** The name of the player. */
    private final String name;
    
    /**
     * Constructor to initialize a player with a given name.
     * 
     * @param name The name of the player
     */
    public Player(String name) {
        this.name = name;
    }
    
    /**
     * Makes a move in the game.
     * This is a placeholder implementation that simply prints a message.
     * In a full implementation, this would contain logic to place a stone on the board.
     */
    public void makeMove() {
        System.out.println(name + " makes a move.");
    }
}