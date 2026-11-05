/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing scores.
 */
public class ScoreBoard {
    
    // Current score value
    private int score;
    
    /**
     * Default constructor for ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In a real implementation, this might be called when enemies are destroyed or other events occur.
     */
    public void updateScore() {
        // For now, we'll just increment the score by a fixed amount
        // In a real implementation, this would be more sophisticated
        score += 10;
    }
    
    /**
     * Gets the current score.
     * 
     * @return current score value
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        score = 0;
    }
}