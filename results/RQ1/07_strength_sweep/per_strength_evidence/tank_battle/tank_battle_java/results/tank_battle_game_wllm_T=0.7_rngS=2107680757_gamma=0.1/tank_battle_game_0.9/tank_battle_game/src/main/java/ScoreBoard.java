/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing scores.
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
     * Updates the game score based on game events.
     * In a real implementation, this might be triggered by collisions or other game events.
     */
    public void updateScore() {
        // In a more complex implementation, this method might:
        // - Check for destroyed enemies
        // - Update score based on enemy destruction
        // - Apply bonuses for special actions
        // For now, we'll keep it simple and just increment score for demonstration
        
        // Example: increment score when a bullet hits an enemy
        // This is a placeholder - in a real game, this would be triggered by actual events
        // score += 10; // Uncomment if needed
    }
    
    /**
     * Gets the current score.
     * 
     * @return the current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Sets the score to a specific value.
     * 
     * @param score the score to set
     */
    public void setScore(int score) {
        this.score = score;
    }
    
    /**
     * Adds points to the current score.
     * 
     * @param points the points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }
}