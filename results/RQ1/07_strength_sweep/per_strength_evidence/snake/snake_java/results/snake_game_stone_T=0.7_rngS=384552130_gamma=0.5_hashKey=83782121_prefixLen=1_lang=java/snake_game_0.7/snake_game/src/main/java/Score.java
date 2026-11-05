/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score updates and reset functionality.
 */
public class Score {
    // Current score value
    private int currentScore;

    /**
     * Default constructor for the Score class.
     * Initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }

    /**
     * Updates the score when the snake eats food.
     * Increments the score by a fixed amount.
     */
    public void update() {
        // Increment score by 10 points for each food eaten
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
    public int getValue() {
        return this.currentScore;
    }
}