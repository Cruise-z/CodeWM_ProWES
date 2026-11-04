/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores.
 */
public class ScoreBoard {
    
    // Current score
    private int score;
    
    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In a real implementation, this would be called when events occur like destroying enemies.
     */
    public void updateScore() {
        // For now, we'll just increment the score for demonstration purposes
        // In a real implementation, this would be based on game events
        score += 10;
    }
    
    /**
     * Gets the current score.
     * 
     * @return The current score
     */
    public int getScore() {
        return score;
    }
}