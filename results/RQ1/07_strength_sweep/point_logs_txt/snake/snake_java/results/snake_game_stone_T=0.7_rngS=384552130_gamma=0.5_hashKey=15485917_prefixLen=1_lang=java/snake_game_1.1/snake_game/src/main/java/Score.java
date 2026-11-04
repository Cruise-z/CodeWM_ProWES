/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score updates and provides access to the current score.
 */
public class Score {
    /** The current score of the game */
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
     * This is typically called at the start of a new game.
     */
    public void reset() {
        this.currentScore = 0;
    }

    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return this.currentScore;
    }
}