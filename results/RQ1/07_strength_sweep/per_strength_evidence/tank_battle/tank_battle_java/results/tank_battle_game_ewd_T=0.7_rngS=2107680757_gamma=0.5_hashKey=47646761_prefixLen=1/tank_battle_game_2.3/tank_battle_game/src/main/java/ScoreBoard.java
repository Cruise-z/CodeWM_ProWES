/**
 * ScoreBoard class keeps track of the game score.
 * It implements the pure rule for updating scores based on game events.
 */
public class ScoreBoard {
    // Score tracking
    private int score;

    /**
     * Constructor initializes the score board with a default score of 0.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on game events.
     * In a real implementation, this might increase score when enemies are hit.
     * For now, it just increments the score by a fixed amount for demonstration.
     */
    public void updateScore() {
        // Simple scoring rule: increment score by 10 for each game cycle
        this.score += 10;
    }

    /**
     * Gets the current score.
     * 
     * @return Current score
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