/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing the game score.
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
     * This is a placeholder implementation - in a real game, this would be
     * called with appropriate parameters to reflect scoring events.
     */
    public void updateScore() {
        // In a more complex implementation, this method would:
        // - Check for destroyed enemies
        // - Add points for successful hits
        // - Apply penalties for player damage
        // For now, we'll just increment the score by a fixed amount
        // as an example of how scoring might work
        
        // Example scoring logic:
        // score += 10; // Add 10 points for each bullet hit
        // score += 50; // Add 50 points for destroying an enemy
        // score -= 10; // Deduct 10 points for taking damage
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
        this.score += points;
    }
}