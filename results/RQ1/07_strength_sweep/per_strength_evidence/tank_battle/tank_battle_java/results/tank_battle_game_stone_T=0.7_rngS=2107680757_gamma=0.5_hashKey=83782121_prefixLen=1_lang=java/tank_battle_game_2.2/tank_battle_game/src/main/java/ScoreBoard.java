/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores.
 */
public class ScoreBoard {
    // Current score of the game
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
     * In this simple implementation, score increases when enemies are hit.
     */
    public void updateScore() {
        // In a more complex game, this method would contain logic
        // to update score based on various game events like:
        // - Enemy destroyed
        // - Power-ups collected
        // - Time bonuses
        // For now, we'll just keep the score as is since no specific
        // scoring logic was defined in the requirements
        
        // Placeholder for future scoring logic
        // Example: score += 100; // Award points for destroying an enemy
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
}