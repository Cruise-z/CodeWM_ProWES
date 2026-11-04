/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for scoring.
 */
public class ScoreBoard {
    // Score tracking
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
     * In this simple implementation, we increase score when an enemy is hit.
     */
    public void updateScore() {
        // In a more complex game, this method would contain logic
        // to update score based on various game events like:
        // - Destroying an enemy tank
        // - Collecting power-ups
        // - Completing levels
        // For now, we'll just keep the score at 0 as a placeholder
        // In a real implementation, this would be more sophisticated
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
     * Sets the score to a new value.
     * 
     * @param score new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}