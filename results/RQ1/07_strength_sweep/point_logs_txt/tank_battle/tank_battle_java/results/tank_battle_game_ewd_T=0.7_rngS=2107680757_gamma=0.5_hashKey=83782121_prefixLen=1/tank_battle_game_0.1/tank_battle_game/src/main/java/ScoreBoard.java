/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing scores.
 */
public class ScoreBoard {
    // Current score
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
     * In a real implementation, this would be called when collisions occur or other events happen.
     */
    public void updateScore() {
        // In a more complex implementation, this method would contain logic
        // to update the score based on game events like destroying enemies, etc.
        // For now, we'll just increment the score by a fixed amount for demonstration.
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
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}