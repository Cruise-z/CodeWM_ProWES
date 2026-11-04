/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores
 * based on game events such as tank destructions and hits.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    /**
     * Constructor initializes the score board with zero points.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score based on game events.
     * In a real implementation, this would be called after detecting collisions
     * and determining what actions contributed to score changes.
     */
    public void updateScore() {
        // For this exercise, we'll just increment score for demonstration
        // In a real game, this would be more complex and based on actual game events
        this.score += 10;
    }
    
    /**
     * Gets the current score.
     * 
     * @return current score value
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