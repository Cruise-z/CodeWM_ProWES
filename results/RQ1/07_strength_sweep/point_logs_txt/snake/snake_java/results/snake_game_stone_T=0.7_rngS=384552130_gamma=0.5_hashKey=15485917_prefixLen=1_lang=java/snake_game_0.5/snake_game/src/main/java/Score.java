/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on food consumption.
 */
public class Score {
    /** The current score of the player */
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
     * Increments the score by one point.
     */
    public void update() {
        this.currentScore++;
    }

    /**
     * Resets the score to zero.
     * Called when the game is initialized or restarted.
     */
    public void reset() {
        this.currentScore = 0;
    }

    /**
     * Gets the current score.
     *
     * @return The current score as an integer
     */
    public int getCurrentScore() {
        return this.currentScore;
    }
}