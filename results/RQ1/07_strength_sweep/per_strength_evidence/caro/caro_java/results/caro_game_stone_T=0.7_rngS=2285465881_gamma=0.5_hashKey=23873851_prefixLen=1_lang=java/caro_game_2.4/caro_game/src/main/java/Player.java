/**
 * Player class represents a player in the Caro game.
 * It handles player actions such as making moves.
 */
public class Player {
    /** The name of the player. */
    private final String name;

    /**
     * Constructor to initialize a player with a given name.
     *
     * @param name the name of the player
     */
    public Player(String name) {
        this.name = name;
    }

    /**
     * Makes a move in the game.
     * In a more complex implementation, this would involve
     * selecting a position on the board and updating the game state.
     */
    public void makeMove() {
        System.out.println(name + " makes a move.");
    }
}