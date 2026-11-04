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
     * Makes a move in the Caro game.
     * In a real implementation, this would contain the logic for placing a stone.
     *
     * @param row The row coordinate where the move is made
     * @param col The column coordinate where the move is made
     * @return true if the move was successfully made, false otherwise
     */
    public boolean makeMove(int row, int col) {
        // For now, we just print that a move was made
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