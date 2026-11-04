/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score updates and reset functionality.
 */
public class Score {
    // Current score value
    private int currentScore;

    /**
     * Constructor for Score class.
     * Initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }

    /**
     * Updates the score when food is consumed.
     * Increases the score by a fixed amount (e.g., 10 points).
     */
    public void update() {
        this.currentScore += 10;
    }

    /**
     * Resets the score to zero.
     * Called when the game is restarted or initialized.
     */
    public void reset() {
        this.currentScore = 0;
    }

    /**
     * Gets the current score.
     *
     * @return the current score value
     */
    public int getCurrentScore() {
        return this.currentScore;
    }
}