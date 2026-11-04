/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the core scoring rules for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Default initial score
    private static final int DEFAULT_SCORE = 0;
    
    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to the default value.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Update the game score based on game events.
     * This method implements the core scoring logic.
     */
    public void updateScore() {
        // In a more complete implementation, this would calculate score based on:
        // - Enemy kills
        // - Time survived
        // - Accuracy
        // For now, we'll just keep track of a basic score
        
        // Example scoring logic (can be expanded)
        // This is a placeholder - actual scoring would depend on game events
        this.score += 10; // Add 10 points for each update (simplified)
    }
    
    /**
     * Get the current score.
     *
     * @return current score
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Reset the score to zero.
     */
    public void resetScore() {
        this.score = DEFAULT_SCORE;
    }
}