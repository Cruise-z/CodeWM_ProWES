/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on snake length.
 */
public class Score {
    /** The current score of the player */
    private int currentScore;

    /**
     * Default constructor for Score.
     * Initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }

    /**
     * Updates the score based on the current length of the snake.
     * Each unit of length increases the score by 10 points.
     *
     * @param length the current length of the snake
     */
    public void update(int length) {
        this.currentScore += length * 10;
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
     * @return the current score
     */
    public int getScore() {
        return this.currentScore;
    }
}