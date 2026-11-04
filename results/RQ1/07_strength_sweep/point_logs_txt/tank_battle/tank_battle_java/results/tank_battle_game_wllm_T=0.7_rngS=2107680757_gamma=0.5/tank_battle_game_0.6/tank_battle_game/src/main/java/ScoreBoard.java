/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores.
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
     * In a real implementation, this would handle scoring logic.
     */
    public void updateScore() {
        // In a simple implementation, we could increment score for each enemy destroyed
        // For now, we'll just keep track of the score without changing it
        // This method can be extended to implement actual scoring rules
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
     * Sets the score to a new value.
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