/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores.
 */
public class ScoreBoard {
    // Current game score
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
     * In a real implementation, this would be called when events like
     * tank destruction or bullet hits occur.
     */
    public void updateScore() {
        // In a real game, this method would contain logic to update score
        // based on game events such as destroying enemies or hitting targets
        // For now, we'll just increment the score by a fixed amount
        // as an example of how the score might be updated
        this.score += 10;
    }
    
    /**
     * Gets the current game score.
     * 
     * @return The current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Sets the game score to a specific value.
     * 
     * @param score The new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}