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
     * @param name the name of the player
     */
    public Player(String name) {
        this.name = name;
    }

    /**
     * Makes a move at the specified position on the game board.
     * In a real implementation, this would update the game state.
     *
     * @param row the row position of the move
     * @param col the column position of the move
     */
    public void makeMove(int row, int col) {
        // In a more complete implementation, this would interact with the game board
        // For now, we'll just print a message indicating the move
        System.out.println(name + " makes a move at (" + row + ", " + col + ")");
    }

    /**
     * Gets the name of the player.
     *
     * @return the player's name
     */
    public String getName() {
        return name;
    }
}