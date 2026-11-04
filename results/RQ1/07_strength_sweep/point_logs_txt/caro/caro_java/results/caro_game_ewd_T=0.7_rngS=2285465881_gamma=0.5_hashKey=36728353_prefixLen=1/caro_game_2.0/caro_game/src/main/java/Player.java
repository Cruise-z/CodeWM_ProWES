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
     * Makes a move at the specified position.
     * In a real implementation, this would update the game board.
     *
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     */
    public void makeMove(int row, int col) {
        System.out.println(name + " makes a move at (" + row + ", " + col + ")");
    }
}