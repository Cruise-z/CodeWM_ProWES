/**
 * Player class represents a player in the Caro game.
 * It handles player actions such as making moves.
 */
public class Player {
    /** The name of the player. */
    private final String name;

    /**
     * Constructor initializes a player with a given name.
     *
     * @param name The name of the player
     */
    public Player(String name) {
        this.name = name;
    }

    /**
     * Gets the name of the player.
     *
     * @return The name of the player
     */
    public String getName() {
        return name;
    }

    /**
     * Makes a move at the specified coordinates.
     * This method would typically interact with the game board.
     *
     * @param row The row coordinate where the move is made
     * @param col The column coordinate where the move is made
     */
    public void makeMove(int row, int col) {
        // In a full implementation, this would place a mark on the board
        // For now, we'll just print the move information
        System.out.println(name + " makes a move at (" + row + ", " + col + ")");
    }
}