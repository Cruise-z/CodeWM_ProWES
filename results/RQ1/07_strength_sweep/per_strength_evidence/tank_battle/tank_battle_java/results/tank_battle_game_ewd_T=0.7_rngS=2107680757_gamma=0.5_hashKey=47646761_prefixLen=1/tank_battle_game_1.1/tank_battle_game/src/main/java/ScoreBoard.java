/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing the game score.
 */
public class ScoreBoard {
    
    // Current game score
    private int score;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In a real implementation, this method would be called when events occur
     * such as destroying an enemy tank or hitting a target.
     */
    public void updateScore() {
        // In a real implementation, this would contain logic to update score
        // based on game events like destroying tanks, hitting targets, etc.
        // For now, we'll just increment the score as a placeholder
        this.score += 10;
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }
}