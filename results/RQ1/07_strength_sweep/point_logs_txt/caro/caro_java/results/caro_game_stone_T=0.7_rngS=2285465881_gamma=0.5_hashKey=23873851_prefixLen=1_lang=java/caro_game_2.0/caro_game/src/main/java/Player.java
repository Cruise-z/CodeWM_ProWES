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
     * Makes a move in the game.
     * In a real implementation, this would contain logic to place a stone on the board.
     * For now, it just prints a message indicating the move was made.
     */
    public void makeMove() {
        System.out.println(name + " makes a move.");
    }
}