/**
 * ScoreBoard class keeps track of the game score.
 * It implements the core scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    /**
     * Constructor to initialize the score board with a default score of 0.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on collisions and game events.
     * In a real implementation, this would be called after collision detection
     * to update the score based on hits, kills, etc.
     */
    public void updateScore() {
        // For demonstration purposes, we'll increment the score
        // In a real implementation, this would be based on actual game events
        this.score += 10;
    }
    
    /**
     * Gets the current score of the game.
     *
     * @return Current score
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}