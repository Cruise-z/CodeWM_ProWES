/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for scoring updates.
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
     * In a real implementation, this would handle scoring logic.
     */
    public void updateScore() {
        // Simple scoring logic - increase score for each bullet fired
        // This is a placeholder implementation
        // In a real game, this might increase based on kills, time survived, etc.
        score += 1;
    }
    
    /**
     * Gets the current game score.
     * 
     * @return current score value
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Resets the game score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}