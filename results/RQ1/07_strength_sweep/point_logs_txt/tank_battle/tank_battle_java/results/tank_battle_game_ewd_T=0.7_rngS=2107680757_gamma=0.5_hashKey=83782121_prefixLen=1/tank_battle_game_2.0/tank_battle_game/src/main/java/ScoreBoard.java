/**
 * ScoreBoard class keeps track of the game score.
 * It provides methods to update the score based on game events.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    /**
     * Constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on current game events.
     * In this simplified implementation, it just increments the score.
     */
    public void updateScore() {
        // Increment score for each game tick (simplified)
        this.score += 1;
    }
    
    /**
     * Gets the current score.
     * 
     * @return current score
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