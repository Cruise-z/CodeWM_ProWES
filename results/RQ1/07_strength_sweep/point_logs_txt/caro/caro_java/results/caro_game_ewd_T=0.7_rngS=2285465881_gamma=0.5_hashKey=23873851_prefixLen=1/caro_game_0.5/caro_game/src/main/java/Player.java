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
     * Makes a move in the game.
     * This method would typically interact with the game board
     * and validate the move against game rules.
     *
     * @param row The row coordinate where the move is made
     * @param col The column coordinate where the move is made
     * @return true if the move was successfully made, false otherwise
     */
    public boolean makeMove(int row, int col) {
        // In a real implementation, this would:
        // 1. Validate the position (row, col) is within bounds
        // 2. Check if the position is already occupied
        // 3. Place the player's mark on the board
        // 4. Return true if successful, false otherwise
        
        // For now, we'll simulate a successful move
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