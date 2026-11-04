/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for scoring.
 */
public class ScoreBoard {
    // Score tracking
    private int score;
    private static final int DEFAULT_SCORE = 0;

    /**
     * Default constructor for ScoreBoard class.
     * Initializes score to default value.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Updates the game score based on game events.
     * For example, when an enemy tank is destroyed, the score increases.
     */
    public void updateScore() {
        // In a more complex implementation, this method would contain
        // logic to calculate and update the score based on game events
        // For now, we'll keep it simple and just increment the score
        // when called (as a placeholder for actual scoring logic)
        this.score += 10;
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
     * Sets the score to a specific value.
     *
     * @param score new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}