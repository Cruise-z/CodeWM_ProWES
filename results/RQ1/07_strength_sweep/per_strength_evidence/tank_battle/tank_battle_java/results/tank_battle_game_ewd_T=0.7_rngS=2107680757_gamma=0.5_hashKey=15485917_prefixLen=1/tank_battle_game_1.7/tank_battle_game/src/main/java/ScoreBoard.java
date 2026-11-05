/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score based on game events.
     * This is a simplified implementation that increases score when enemies are hit.
     * In a more complex game, this could include different points for different actions.
     */
    public void updateScore() {
        // In a real game, this would be called with appropriate parameters
        // For now, we'll just increment the score for demonstration purposes
        // This is a placeholder for more complex scoring logic
        this.score += 10; // Simple scoring: 10 points per update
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
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}