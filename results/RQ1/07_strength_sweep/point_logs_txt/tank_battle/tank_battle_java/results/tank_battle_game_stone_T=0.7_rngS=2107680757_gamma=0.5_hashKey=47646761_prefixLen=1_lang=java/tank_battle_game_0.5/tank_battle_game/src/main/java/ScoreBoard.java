/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing game scores.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    /**
     * Constructor initializes the score board with a default score of 0.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * This is a placeholder implementation that demonstrates the concept.
     * In a real implementation, this method would be called with appropriate
     * parameters to determine how much to increment the score.
     */
    public void updateScore() {
        // In a real game, this method would contain logic to update score
        // based on kills, time survived, etc.
        // For now, we'll just increment by a fixed amount for demonstration
        // This is a simplified implementation
        score += 10;
    }
    
    /**
     * Gets the current game score.
     *
     * @return the current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Resets the game score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}