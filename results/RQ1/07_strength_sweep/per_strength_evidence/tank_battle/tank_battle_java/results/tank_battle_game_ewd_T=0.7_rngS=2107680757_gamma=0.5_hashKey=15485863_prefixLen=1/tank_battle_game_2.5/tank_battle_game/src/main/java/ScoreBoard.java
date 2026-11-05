/**
 * ScoreBoard class keeps track of the game score.
 * It provides methods to update and retrieve the current score.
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
     * In a real implementation, this would be called when enemies are destroyed
     * or other scoring events occur.
     */
    public void updateScore() {
        // In this simplified implementation, we just increment the score
        // A real game would have more complex scoring logic
        this.score += 10;
    }
    
    /**
     * Gets the current score.
     * 
     * @return current score value
     */
    public int getScore() {
        return this.score;
    }
}