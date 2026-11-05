/**
 * ScoreBoard class keeps track of the game score.
 * It handles updating and managing the score based on game events.
 */
public class ScoreBoard {
    // Score tracking
    private int score;
    private static final int DEFAULT_SCORE = 0;

    /**
     * Constructor initializes the score board with a default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Updates the score based on game events.
     * This method currently increments the score by 10 points for each successful hit.
     * In a more complex implementation, this could be based on different event types.
     */
    public void updateScore() {
        // For now, we'll just increment the score by 10 points for each hit
        // This can be expanded to handle different scoring rules
        this.score += 10;
    }

    /**
     * Gets the current score.
     *
     * @return the current score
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