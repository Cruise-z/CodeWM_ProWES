/**
 * Player class represents a player in the Caro game.
 * It handles player actions such as making moves.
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
     * Makes a move in the Caro game.
     * This method would typically interact with the game board and rules.
     * For this implementation, it just prints a message indicating the move.
     *
     * @param row the row coordinate of the move
     * @param col the column coordinate of the move
     * @return true if the move was successful, false otherwise
     */
    public boolean makeMove(int row, int col) {
        // In a full implementation, this would involve:
        // 1. Validating the move coordinates
        // 2. Checking if the position is available
        // 3. Updating the game board
        // 4. Checking for win conditions
        
        System.out.println(name + " makes a move at (" + row + ", " + col + ")");
        return true;
    }
}