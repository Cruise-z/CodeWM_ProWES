/**
 * Player class represents a player in the Caro game.
 * It handles player actions such as making moves.
 */
public class Player {
    /** The name of the player. */
    private final String name;

    /**
     * Constructor initializes the player with a given name.
     *
     * @param name The name of the player.
     */
    public Player(String name) {
        this.name = name;
    }

    /**
     * Makes a move in the game.
     * This method would contain the logic for placing a piece on the board.
     *
     * @param row The row where the move is made.
     * @param col The column where the move is made.
     * @return true if the move was successfully made, false otherwise.
     */
    public boolean makeMove(int row, int col) {
        // In a full implementation, this would involve:
        // 1. Validating the move coordinates
        // 2. Updating the game board
        // 3. Checking for win conditions
        // For now, we'll just return true to indicate the move is accepted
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