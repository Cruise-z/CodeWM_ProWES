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
     * @param name The name of the player
     */
    public Player(String name) {
        this.name = name;
    }

    /**
     * Makes a move for the player.
     * This method would typically contain the logic for placing a stone on the board.
     * For now, it's a placeholder that just prints a message.
     *
     * @param row The row where the move is made
     * @param col The column where the move is made
     * @return true if the move was successful, false otherwise
     */
    public boolean makeMove(int row, int col) {
        // In a real implementation, this would involve:
        // 1. Validating the position
        // 2. Placing a stone on the board
        // 3. Returning whether the move was valid
        
        System.out.println(name + " makes a move at (" + row + ", " + col + ")");
        return true;
    }

    /**
     * Gets the name of the player.
     *
     * @return The name of the player
     */
    public String getName() {
        return name;
    }
}