/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores.
 */
public class ScoreBoard {
    // Score tracking
    private int score;
    private static final int DEFAULT_SCORE = 0;

    /**
     * Constructor for the ScoreBoard class.
     * Initializes score to default value.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Updates the score based on game events.
     * In a real implementation, this would be called after detecting collisions
     * and determining score changes.
     */
    public void updateScore() {
        // Placeholder for score update logic
        // In a real game, this might increment score for hits, etc.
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

    /**
     * Adds points to the current score.
     *
     * @param points points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }
}