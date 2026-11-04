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
     * @param name The name of the player.
     */
    public Player(String name) {
        this.name = name;
    }

    /**
     * Makes a move in the game.
     * This method would typically contain the logic for placing a stone on the board.
     * For now, it just prints a message indicating the move.
     *
     * @param row The row where the move is made.
     * @param col The column where the move is made.
     */
    public void makeMove(int row, int col) {
        System.out.println(name + " makes a move at (" + row + ", " + col + ")");
    }
}