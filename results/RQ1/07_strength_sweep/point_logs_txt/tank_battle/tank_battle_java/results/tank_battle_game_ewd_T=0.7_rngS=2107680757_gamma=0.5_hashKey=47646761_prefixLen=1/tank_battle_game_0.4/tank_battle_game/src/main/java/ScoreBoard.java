/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing game scores.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    /**
     * Constructor initializes the score board with a default score of 0.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * This is a placeholder implementation that demonstrates the concept.
     * In a real implementation, this method would be called with appropriate
     * parameters to determine how much to increment the score.
     */
    public void updateScore() {
        // In a more complex implementation, this method would:
        // - Check for killed enemies
        // - Check for player damage taken
        // - Update score based on these events
        // For now, we'll just increment score by a fixed amount for demonstration
        
        // Example: Increment score when an enemy is destroyed
        // This would typically be called from Game class with proper event handling
        // score += 100; // Uncomment and modify as needed
    }
    
    /**
     * Gets the current game score.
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
    
    /**
     * Adds points to the current score.
     *
     * @param points the points to add
     */
    public void addPoints(int points) {
        if (points > 0) {
            this.score += points;
        }
    }
}