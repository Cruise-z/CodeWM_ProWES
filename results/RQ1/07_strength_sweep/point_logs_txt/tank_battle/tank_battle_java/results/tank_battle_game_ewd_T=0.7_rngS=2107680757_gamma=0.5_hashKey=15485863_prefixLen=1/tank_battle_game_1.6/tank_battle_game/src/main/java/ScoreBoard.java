/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for scoring.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score based on game events.
     * In this basic implementation, the score increases by 10 points
     * for each enemy tank destroyed.
     * 
     * @param enemiesDestroyed the number of enemy tanks destroyed
     */
    public void updateScore(int enemiesDestroyed) {
        this.score += enemiesDestroyed * 10;
    }
    
    /**
     * Updates the score based on game events with default value.
     * This method is called when no specific number of enemies are provided.
     * 
     * @param enemiesDestroyed the number of enemy tanks destroyed
     */
    public void updateScore() {
        // Default behavior - increase score by 10 for each enemy destroyed
        // This would typically be called with a parameter in real implementation
        // For now, we'll assume one enemy was destroyed
        this.score += 10;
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
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}