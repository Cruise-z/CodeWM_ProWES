/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Score tracking
    private int score;
    private static final int DEFAULT_SCORE = 0;

    /**
     * Default constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Updates the game score based on game events.
     * For example, when a tank is destroyed or a bullet hits a target.
     * This implementation is a placeholder that increases score by 100 for each call.
     * In a more complex implementation, this would be based on actual game events.
     */
    public void updateScore() {
        // Simple scoring logic - increase score by 100 for demonstration
        // In a real implementation, this would be based on actual game events
        this.score += 100;
    }

    /**
     * Gets the current score.
     *
     * @return current score
     */
    public int getScore() {
        return score;
    }

    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = DEFAULT_SCORE;
    }
}