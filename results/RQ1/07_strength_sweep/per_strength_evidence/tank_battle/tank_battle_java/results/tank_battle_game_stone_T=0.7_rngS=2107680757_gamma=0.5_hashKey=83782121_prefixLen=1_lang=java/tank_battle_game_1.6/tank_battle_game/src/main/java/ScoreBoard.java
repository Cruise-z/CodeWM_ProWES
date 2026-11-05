/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing the score.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Update the score based on game events.
     * In a real implementation, this would be called when enemies are destroyed or other scoring events occur.
     */
    public void updateScore() {
        // For now, we'll just increment the score by 10 for demonstration purposes
        // In a full implementation, this would be more complex and event-driven
        this.score += 10;
    }
    
    /**
     * Get the current score.
     * 
     * @return current score
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Reset the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}