/**
 * Player class represents a player in the Caro game.
 * It handles player actions such as making moves on the game board.
 */
public class Player {
    /** The name of the player. */
    private final String name;

    /**
     * Constructor for Player class.
     *
     * @param name the name of the player
     */
    public Player(String name) {
        this.name = name;
    }

    /**
     * Makes a move at the specified position on the game board.
     * This method would typically update the game state to reflect the move.
     *
     * @param row the row index where the move is made
     * @param col the column index where the move is made
     */
    public void makeMove(int row, int col) {
        System.out.println(name + " makes a move at (" + row + ", " + col + ")");
        // In a full implementation, this would update the game board state
        // For now, we just print the action
    }
}