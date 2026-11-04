/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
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
     * This method is called during the game loop to update the score.
     * For example, when an enemy is destroyed, points are added.
     */
    public void updateScore() {
        // In a more complex implementation, this method might:
        // - Check for destroyed enemies
        // - Add points for each destruction
        // - Apply multipliers or bonuses
        // For now, we'll keep it simple and just increment score
        // when certain conditions are met (e.g., after collision detection)
        
        // Placeholder implementation - in a real game this would be more complex
        // and might depend on game state or events
        this.score += 10; // Add 10 points for each update (example)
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
     * @param score the new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}