/**
 * Player class represents a player in the Caro game.
 * It handles player-specific actions like making moves.
 */
public class Player {
    /** The name of the player. */
    private final String name;

    /**
     * Constructs a new Player with the specified name.
     *
     * @param name the name of the player
     */
    public Player(String name) {
        this.name = name;
    }

    /**
     * Makes a move in the game.
     * This method currently just prints a message indicating the move.
     * In a full implementation, this would contain logic for placing a piece.
     *
     * @param row the row where the move is made
     * @param col the column where the move is made
     */
    public void makeMove(int row, int col) {
        System.out.println(name + " makes a move at (" + row + ", " + col + ")");
    }

    /**
     * Gets the name of the player.
     *
     * @return the name of the player
     */
    public String getName() {
        return name;
    }
}