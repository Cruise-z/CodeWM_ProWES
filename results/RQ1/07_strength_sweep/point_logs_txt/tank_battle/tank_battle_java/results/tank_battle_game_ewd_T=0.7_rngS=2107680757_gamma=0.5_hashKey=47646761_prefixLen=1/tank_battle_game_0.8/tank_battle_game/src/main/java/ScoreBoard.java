/**
 * ScoreBoard class keeps track of the game score.
 * It implements the pure rule for updating scores based on game events.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    // Default initial score
    private static final int INITIAL_SCORE = 0;
    
    /**
     * Constructor initializes the score board with a default score.
     */
    public ScoreBoard() {
        this.score = INITIAL_SCORE;
    }
    
    /**
     * Updates the score based on game events.
     * In a real implementation, this would be called with appropriate event data.
     */
    public void updateScore() {
        // For now, we'll just increment the score as a placeholder
        // In a real implementation, this would be based on actual game events
        this.score += 1;
    }
    
    /**
     * Gets the current score.
     * 
     * @return current score
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = INITIAL_SCORE;
    }
}