/**
 * ScoreBoard class keeps track of the game score.
 * It updates the score based on game events such as tank destructions.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;

    /**
     * Constructor initializes the score board with a default score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on game events.
     * In a real implementation, this would be called when tanks are destroyed.
     */
    public void updateScore() {
        // For now, we'll just increment the score for demonstration purposes
        // In a more complex game, this might be triggered by specific events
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