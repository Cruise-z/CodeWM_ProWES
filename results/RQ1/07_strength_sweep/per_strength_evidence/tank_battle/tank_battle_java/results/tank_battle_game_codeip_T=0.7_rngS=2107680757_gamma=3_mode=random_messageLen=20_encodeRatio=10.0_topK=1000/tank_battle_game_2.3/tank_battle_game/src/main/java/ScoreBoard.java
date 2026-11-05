/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores
 * based on game events such as tank destructions.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    /**
     * Constructor for ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score based on game events.
     * This method currently increments the score when enemies are destroyed.
     * In a more complex implementation, this could handle various scoring rules.
     */
    public void updateScore() {
        // In a real implementation, this method would contain logic
        // to update score based on collisions, destroyed tanks, etc.
        // For now, we'll just increment score for demonstration purposes.
        // In a full implementation, this would be triggered by collision detection
        // or other game events.
        this.score += 10;
    }
    
    /**
     * Gets the current score.
     * 
     * @return Current score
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