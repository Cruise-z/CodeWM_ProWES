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
     * Makes a move for the player.
     * In a full implementation, this would contain the logic for placing a stone.
     * For now, it simply prints a message indicating the move.
     * 
     * @param row The row coordinate where the move is made
     * @param col The column coordinate where the move is made
     */
    public void makeMove(int row, int col) {
        System.out.println(name + " makes a move at (" + row + ", " + col + ")");
    }
}