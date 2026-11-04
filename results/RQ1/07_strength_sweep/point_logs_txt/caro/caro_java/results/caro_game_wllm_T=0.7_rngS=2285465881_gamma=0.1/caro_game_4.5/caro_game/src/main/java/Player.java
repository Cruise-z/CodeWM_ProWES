/**
 * Player class represents a player in the Caro game.
 * This class handles player actions such as making moves.
 */
public class Player {
    
    /** The name of the player */
    private final String playerName;
    
    /**
     * Constructor for the Player class.
     * 
     * @param playerName the name of the player
     */
    public Player(String playerName) {
        this.playerName = playerName;
    }
    
    /**
     * Makes a move in the game.
     * This method simulates a player making a move.
     * In a full implementation, this would involve interacting with the game board.
     */
    public void makeMove() {
        System.out.println(playerName + " makes a move.");
    }
}