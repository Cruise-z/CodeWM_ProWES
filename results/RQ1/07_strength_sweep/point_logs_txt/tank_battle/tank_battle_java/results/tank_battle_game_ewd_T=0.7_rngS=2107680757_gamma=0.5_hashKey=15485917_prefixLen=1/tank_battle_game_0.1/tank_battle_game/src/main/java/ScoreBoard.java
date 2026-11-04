/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    /**
     * Constructor initializes the score board with zero score.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In a simplified implementation, increases score when enemies are hit.
     */
    public void updateScore() {
        // In a more complex game, this method would contain logic to update score
        // based on various game events like enemy kills, bonuses, etc.
        // For now, we'll just increment score for demonstration purposes.
        // In a real implementation, this might be called with specific event parameters.
        this.score += 1;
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