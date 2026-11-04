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
     * @param name the name of the player
     */
    public Player(String name) {
        this.name = name;
    }
    
    /**
     * Makes a move for the player at the specified position.
     * This method would typically update the game board with the player's move.
     *
     * @param row the row index where the move is made
     * @param col the column index where the move is made
     */
    public void makeMove(int row, int col) {
        // In a real implementation, this would update the game board
        // For now, we just print the action
        System.out.println(name + " makes a move at (" + row + ", " + col + ")");
    }
}