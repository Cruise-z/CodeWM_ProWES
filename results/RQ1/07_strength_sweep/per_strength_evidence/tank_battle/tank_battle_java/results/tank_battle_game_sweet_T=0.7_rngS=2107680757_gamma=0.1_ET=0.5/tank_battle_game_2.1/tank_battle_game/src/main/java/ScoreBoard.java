/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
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
     * This method is called during the game loop to update the score.
     * In a real implementation, this might be triggered by various game events
     * such as destroying an enemy tank or collecting power-ups.
     */
    public void updateScore() {
        // Simple score increment - in a real game, this would be more complex
        // For now, we'll just increment the score by a fixed amount
        score += 10;
    }
    
    /**
     * Gets the current score.
     *
     * @return current score value
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Resets the score to zero.
     * This method can be used to start a new game or reset scores.
     */
    public void resetScore() {
        this.score = 0;
    }
}