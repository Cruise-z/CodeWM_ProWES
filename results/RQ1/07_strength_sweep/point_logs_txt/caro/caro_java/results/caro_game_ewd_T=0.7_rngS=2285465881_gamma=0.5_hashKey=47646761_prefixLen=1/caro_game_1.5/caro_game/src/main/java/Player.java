/**
 * Player class represents a player in the Caro game.
 * It handles player actions such as making moves on the game board.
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
     * Makes a move at the specified position on the game board.
     * 
     * @param row The row index where the move is made
     * @param col The column index where the move is made
     */
    public void makeMove(int row, int col) {
        // In a real implementation, this would interact with the game board
        // For now, we'll just print the move information
        System.out.println(name + " makes a move at (" + row + ", " + col + ")");
    }
}