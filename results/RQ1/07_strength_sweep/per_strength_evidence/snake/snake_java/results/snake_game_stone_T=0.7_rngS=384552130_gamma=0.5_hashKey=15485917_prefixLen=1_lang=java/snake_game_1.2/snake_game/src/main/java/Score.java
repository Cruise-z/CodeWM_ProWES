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
     * In this simple implementation, each food item increases the score by 10 points.
     */
    public void update() {
        currentScore += 10;
    }

    /**
     * Resets the score to zero.
     * Called when the game starts or restarts.
     */
    public void reset() {
        currentScore = 0;
    }

    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getCurrentScore() {
        return currentScore;
    }
}