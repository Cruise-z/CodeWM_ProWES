/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score updates and provides the current score.
 */
public class Score {
    /** The current score of the game */
    private int currentScore;

    /**
     * Constructor initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }

    /**
     * Updates the score when the snake eats food.
     * Increments the score by a fixed amount.
     */
    public void update() {
        this.currentScore += 10;
    }

    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getCurrentScore() {
        return this.currentScore;
    }
}