/**
 * ScoreBoard class keeps track of the game score.
 * It implements the pure rule for updating scores based on game events.
 */
public class ScoreBoard {
    
    // Current score
    private int score;
    
    /**
     * Constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score based on game events.
     * In a simplified implementation, this increases score when enemies are hit.
     */
    public void updateScore() {
        // In a real implementation, this would:
        // - Check for destroyed enemies
        // - Increase score accordingly
        // - Handle other scoring events
        
        // For now, we'll just increment score for demonstration
        // In a more complex game, this might check collision results
        this.score += 10;
    }
    
    /**
     * Gets the current score.
     * 
     * @return current score value
     */
    public int getScore() {
        return this.score;
    }
}