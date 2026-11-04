/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    /**
     * Default constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * This method is called during the game loop to update the score.
     * In a simple implementation, it could be a no-op or increment score
     * for certain events like destroying an enemy.
     */
    public void updateScore() {
        // Simple scoring logic - in a real game this would be more complex
        // For now, we'll just increment score for demonstration purposes
        // In a real implementation, this might be called with specific event parameters
        // to determine how much to increment the score
        this.score += 10; // Add 10 points for each update (example)
    }
    
    /**
     * Gets the current score.
     * 
     * @return the current score value
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Resets the score to zero.
     * This method can be used to start a new game or reset after game over.
     */
    public void resetScore() {
        this.score = 0;
    }
}