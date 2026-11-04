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
     * Updates the score when the snake eats food.
     * Increments the score by one point.
     */
    public void update() {
        this.currentScore++;
    }

    /**
     * Resets the score to zero.
     * Called when the game is restarted or reset.
     */
    public void reset() {
        this.currentScore = 0;
    }

    /**
     * Gets the current score.
     *
     * @return the current score value
     */
    public int getScore() {
        return this.currentScore;
    }
}