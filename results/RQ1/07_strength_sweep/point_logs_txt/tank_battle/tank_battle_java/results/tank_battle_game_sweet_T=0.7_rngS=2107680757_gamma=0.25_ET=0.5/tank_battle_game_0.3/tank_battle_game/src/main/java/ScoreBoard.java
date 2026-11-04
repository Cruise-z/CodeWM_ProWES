/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    /**
     * Default constructor for ScoreBoard class.
     * Initializes score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In a real implementation, this would handle scoring logic
     * such as points for destroying enemies or other game events.
     */
    public void updateScore() {
        // Simple scoring logic - increase score by 10 for each update
        // In a real game, this would be more complex and based on actual events
        this.score += 10;
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Sets the score to a specific value.
     *
     * @param score the new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}