/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    
    /** The current score of the game */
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
     * In a simplified implementation, this increases the score when an enemy is hit.
     */
    public void updateScore() {
        // In a real implementation, this would be more complex
        // For now, we'll just increment the score for demonstration purposes
        this.score += 10;
    }
    
    /**
     * Gets the current score.
     * 
     * @return The current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Sets the score to a specific value.
     * 
     * @param score The score to set
     */
    public void setScore(int score) {
        this.score = score;
    }
}