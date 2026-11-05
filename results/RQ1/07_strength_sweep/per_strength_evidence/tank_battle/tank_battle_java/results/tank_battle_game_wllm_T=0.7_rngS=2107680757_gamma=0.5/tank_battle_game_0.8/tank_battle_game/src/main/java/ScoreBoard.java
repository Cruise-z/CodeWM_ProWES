/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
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
     * This is a placeholder implementation that demonstrates how score updates might work.
     * In a full implementation, this would be triggered by game events like destroying tanks.
     */
    public void updateScore() {
        // In a real implementation, this method would be called when game events occur
        // such as destroying an enemy tank or hitting a target
        // For now, we'll just increment the score by a fixed amount as an example
        score += 10;
    }
    
    /**
     * Gets the current game score.
     * 
     * @return Current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Resets the game score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}