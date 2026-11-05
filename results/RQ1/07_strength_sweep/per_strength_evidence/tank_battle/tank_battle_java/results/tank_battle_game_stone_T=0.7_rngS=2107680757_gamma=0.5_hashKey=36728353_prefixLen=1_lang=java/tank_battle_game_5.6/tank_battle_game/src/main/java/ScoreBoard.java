/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule for updating and managing the game score.
 */
public class ScoreBoard {
    /** The current score of the game */
    private int score;
    
    /** Default constructor initializes the score to zero */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Update the game score.
     * In a real implementation, this method would update the score based on game events.
     * For example, when a tank is destroyed or a bullet hits a target.
     */
    public void updateScore() {
        // Simple score update logic - in a real game this would be more complex
        // For now, we'll just increment the score by a fixed amount
        this.score += 10;
    }
    
    /**
     * Get the current game score.
     *
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Reset the game score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}