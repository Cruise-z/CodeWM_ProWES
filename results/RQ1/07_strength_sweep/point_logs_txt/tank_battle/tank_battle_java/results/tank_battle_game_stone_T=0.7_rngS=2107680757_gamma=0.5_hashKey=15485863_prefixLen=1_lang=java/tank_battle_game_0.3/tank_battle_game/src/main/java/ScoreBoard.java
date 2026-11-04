/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing game scores.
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
     * In a real implementation, this would be called when events like enemy destruction occur.
     */
    public void updateScore() {
        // In a simple implementation, we could increment score for each enemy destroyed
        // For now, we'll just demonstrate the concept
        // In a full implementation, this would be triggered by game events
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