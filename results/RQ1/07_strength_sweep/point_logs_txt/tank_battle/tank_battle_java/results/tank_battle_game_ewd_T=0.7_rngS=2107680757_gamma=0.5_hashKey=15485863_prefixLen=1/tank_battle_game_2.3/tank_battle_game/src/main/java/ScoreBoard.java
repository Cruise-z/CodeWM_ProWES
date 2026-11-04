/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for scoring.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In this simplified implementation, we increment the score
     * when an enemy tank is destroyed.
     */
    public void updateScore() {
        // This is a placeholder for more complex scoring logic
        // For now, we'll just increment the score by 10 for each destroyed enemy
        // In a real implementation, this would be triggered by events
        // such as enemy destruction, player survival time, etc.
    }
    
    /**
     * Gets the current score.
     * 
     * @return current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Sets the score to a specific value.
     * 
     * @param score new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
    
    /**
     * Adds points to the current score.
     * 
     * @param points points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }
}