/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score updates and provides access to the current score.
 */
public class Score {
    // Current score value
    private int currentScore;

    /**
     * Default constructor initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }

    /**
     * Updates the score when the snake eats food.
     * Increments the score by a fixed amount (e.g., 10 points).
     */
    public void update() {
        this.currentScore += 10;
    }

    /**
     * Gets the current score.
     *
     * @return Current score value
     */
    public int getCurrentScore() {
        return currentScore;
    }
}