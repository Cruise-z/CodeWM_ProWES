/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score updates and reset functionality.
 */
public class Score {
    /** The current score value */
    private int currentScore;
    
    /** The default initial score */
    private static final int DEFAULT_SCORE = 0;

    /**
     * Constructor for the Score class.
     * Initializes the score with the default value.
     */
    public Score() {
        this.currentScore = DEFAULT_SCORE;
    }

    /**
     * Updates the current score by adding the specified points.
     *
     * @param points the points to add to the current score
     */
    public void update(int points) {
        this.currentScore += points;
    }

    /**
     * Resets the score to the default initial value.
     */
    public void reset() {
        this.currentScore = DEFAULT_SCORE;
    }

    /**
     * Gets the current score value.
     *
     * @return the current score
     */
    public int getValue() {
        return this.currentScore;
    }
}