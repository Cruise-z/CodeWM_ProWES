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
     * In a real implementation, this might be called when tanks are destroyed or other events occur.
     */
    public void updateScore() {
        // Simple scoring logic - in a real game this would be more complex
        // For now, we'll just increment the score for demonstration purposes
        score++;
    }
    
    /**
     * Gets the current score.
     * 
     * @return current score value
     */
    public int getScore() {
        return score;
    }
}