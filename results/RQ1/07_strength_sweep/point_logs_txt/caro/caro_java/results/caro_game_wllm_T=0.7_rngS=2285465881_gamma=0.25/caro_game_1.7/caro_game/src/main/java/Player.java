/**
 * Player class represents a player in the Caro game.
 * It handles player actions such as making moves.
 */
public class Player {
    /** The name of the player. */
    private final String name;

    /**
     * Constructs a new Player instance with the specified name.
     *
     * @param name The name of the player.
     */
    public Player(String name) {
        this.name = name;
    }

    /**
     * Makes a move for the player at the specified position.
     * This method would typically interact with the game board.
     *
     * @param row The row index where the move is made.
     * @param col The column index where the move is made.
     * @return true if the move was successfully made, false otherwise.
     */
    public boolean makeMove(int row, int col) {
        // In a real implementation, this would validate the move
        // and update the game state accordingly
        System.out.println(name + " makes a move at (" + row + ", " + col + ")");
        return true;
    }

    /**
     * Gets the name of the player.
     *
     * @return The name of the player.
     */
    public String getName() {
        return name;
    }
}