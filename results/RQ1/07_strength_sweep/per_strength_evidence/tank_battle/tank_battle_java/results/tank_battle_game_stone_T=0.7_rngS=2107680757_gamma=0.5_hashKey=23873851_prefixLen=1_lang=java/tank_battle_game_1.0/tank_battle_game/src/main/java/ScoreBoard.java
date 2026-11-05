/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores.
 */
public class ScoreBoard {
    // Score tracking
    private int score;
    
    /**
     * Default constructor initializes score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In a real implementation, this would be called when enemies are destroyed
     * or other scoring events occur.
     */
    public void updateScore() {
        // In a simplified implementation, we'll just increment the score
        // In a real game, this would be more sophisticated
        this.score += 10;
    }
    
    /**
     * Gets the current score.
     *
     * @return current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}