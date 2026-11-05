/**
 * Player class represents a player in the Caro game.
 * This class handles player actions such as making moves.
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
     * Gets the name of the player.
     *
     * @return the player's name
     */
    public String getName() {
        return name;
    }

    /**
     * Makes a move in the game.
     * This method would typically interact with the game board,
     * but for now it just prints a message indicating the move.
     *
     * @param row the row coordinate of the move
     * @param col the column coordinate of the move
     */
    public void makeMove(int row, int col) {
        System.out.println(name + " makes a move at (" + row + ", " + col + ")");
    }
}