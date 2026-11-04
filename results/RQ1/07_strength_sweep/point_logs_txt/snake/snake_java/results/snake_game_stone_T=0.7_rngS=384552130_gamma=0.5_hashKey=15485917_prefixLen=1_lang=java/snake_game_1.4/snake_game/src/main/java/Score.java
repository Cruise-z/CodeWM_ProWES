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
     * Updates the score when the snake eats food.
     * In this implementation, each food item increases the score by 10 points.
     */
    public void update() {
        this.currentScore += 10;
    }

    /**
     * Resets the score to zero.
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