/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score updates and reset functionality.
 */
public class Score {
    /** The current score value */
    private int currentScore;

    /**
     * Constructor for the Score class.
     * Initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }

    /**
     * Updates the score by incrementing it by one.
     */
    public void update() {
        this.currentScore++;
    }

    /**
     * Resets the score to zero.
     */
    public void reset() {
        this.currentScore = 0;
    }

    /**
     * Gets the current score value.
     *
     * @return the current score
     */
    public int getScore() {
        return this.currentScore;
    }
}