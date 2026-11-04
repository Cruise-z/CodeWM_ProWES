/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing game scores.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    // Default initial score
    private static final int DEFAULT_SCORE = 0;

    /**
     * Constructor to initialize the scoreboard with a default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Updates the game score based on game events.
     * In a real implementation, this method would be called with appropriate
     * parameters to reflect scoring changes (e.g., destroying an enemy tank).
     */
    public void updateScore() {
        // In a simplified implementation, we just increment the score
        // In a real game, this would be more complex and event-driven
        this.score += 10;
    }

    /**
     * Get the current score.
     * 
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }

    /**
     * Reset the score to zero.
     */
    public void resetScore() {
        this.score = DEFAULT_SCORE;
    }
}