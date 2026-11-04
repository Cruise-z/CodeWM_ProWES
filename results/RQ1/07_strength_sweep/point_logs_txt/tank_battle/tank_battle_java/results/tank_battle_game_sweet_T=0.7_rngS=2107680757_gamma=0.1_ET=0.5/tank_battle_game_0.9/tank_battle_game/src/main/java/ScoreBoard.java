/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule for updating and managing the game score.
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
     * This method implements the core scoring logic.
     */
    public void updateScore() {
        // In a real implementation, this would update score based on game events
        // For now, we'll just increment the score for demonstration purposes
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
}