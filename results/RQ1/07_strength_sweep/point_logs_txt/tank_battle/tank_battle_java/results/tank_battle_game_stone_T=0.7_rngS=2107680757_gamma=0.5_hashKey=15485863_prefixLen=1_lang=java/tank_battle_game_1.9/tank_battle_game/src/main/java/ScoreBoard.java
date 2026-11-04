/**
 * ScoreBoard class keeps track of the game score.
 * It provides methods to update and retrieve the current score.
 */
public class ScoreBoard {
    // Current game score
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
     * This is a placeholder implementation that increments score by 10 for each call.
     * In a real implementation, this would be triggered by specific game events like
     * destroying an enemy tank or hitting a target.
     */
    public void updateScore() {
        // Simple scoring logic - increment score by 10 for each update
        // In a real implementation, this would be more sophisticated
        score += 10;
    }
    
    /**
     * Gets the current score.
     * 
     * @return current score
     */
    public int getScore() {
        return score;
    }
}