/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores based on game events.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    /**
     * Default constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score based on game events.
     * In a real implementation, this might be called after detecting collisions
     * or other game events that affect scoring.
     */
    public void updateScore() {
        // For now, we'll just increment the score by a fixed amount
        // In a more complex game, this would be based on actual game events
        this.score += 10;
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
        this.score = 0;
    }
}