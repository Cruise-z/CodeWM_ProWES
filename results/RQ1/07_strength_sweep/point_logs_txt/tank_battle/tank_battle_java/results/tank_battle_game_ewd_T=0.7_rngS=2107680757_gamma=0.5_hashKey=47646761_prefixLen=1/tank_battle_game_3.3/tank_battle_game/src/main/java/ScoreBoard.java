/**
 * ScoreBoard class keeps track of the game score.
 * It implements the pure rule for updating scores in the tank game.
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
     * In a simple implementation, this could increase score when enemies are hit.
     * For now, it just increments the score by a fixed amount for demonstration.
     */
    public void updateScore() {
        // For simplicity, increment score by 10 points for each update
        // In a real implementation, this would be based on actual game events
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
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}