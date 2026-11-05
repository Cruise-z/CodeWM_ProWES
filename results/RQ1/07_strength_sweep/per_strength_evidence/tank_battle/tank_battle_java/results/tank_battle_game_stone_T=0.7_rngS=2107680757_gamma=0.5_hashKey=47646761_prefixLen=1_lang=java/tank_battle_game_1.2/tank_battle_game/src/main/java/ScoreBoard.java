/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores.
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
     * Updates the game score based on game events.
     * In a simplified implementation, this increases score when enemies are hit.
     */
    public void updateScore() {
        // In a more complex game, this would check for various events
        // For now, we'll just increment score for demonstration purposes
        // In a real implementation, this might be called after detecting enemy hits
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