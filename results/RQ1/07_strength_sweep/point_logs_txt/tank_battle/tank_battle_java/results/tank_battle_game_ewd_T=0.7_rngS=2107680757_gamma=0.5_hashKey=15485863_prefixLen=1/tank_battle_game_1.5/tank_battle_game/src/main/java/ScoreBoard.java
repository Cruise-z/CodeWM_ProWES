/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores based on game events.
 */
public class ScoreBoard {
    // Current score of the game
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
     * This is a placeholder implementation - in a real game this would include
     * logic for different types of scoring events.
     */
    public void updateScore() {
        // In a real implementation, this method would:
        // - Increase score when enemies are destroyed
        // - Decrease score for player damage
        // - Add bonus points for special actions
        
        // For now, we'll just increment the score by a small amount
        // to demonstrate the concept
        this.score += 1;
    }
    
    /**
     * Gets the current score.
     * 
     * @return current score value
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