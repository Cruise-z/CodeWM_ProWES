/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule for updating scores based on game events.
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
     * Updates the score based on game events.
     * In a real implementation, this might be called when tanks are destroyed or other events occur.
     */
    public void updateScore() {
        // For now, we'll just increment the score by a fixed amount
        // In a more complex game, this could be based on kills, time, etc.
        this.score += 10;
    }
    
    /**
     * Gets the current score.
     *
     * @return Current score value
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