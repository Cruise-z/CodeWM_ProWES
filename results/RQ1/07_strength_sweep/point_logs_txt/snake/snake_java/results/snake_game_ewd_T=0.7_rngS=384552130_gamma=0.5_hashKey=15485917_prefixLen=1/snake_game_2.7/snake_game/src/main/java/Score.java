/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on game events.
 */
public class Score {
    /** The current score of the player */
    private int currentScore;
    
    /** The default initial score */
    private static final int DEFAULT_SCORE = 0;

    /**
     * Constructor for the Score class.
     * Initializes the score to the default value.
     */
    public Score() {
        this.currentScore = DEFAULT_SCORE;
    }

    /**
     * Updates the score by adding the specified points.
     * This method is called when the snake eats food.
     *
     * @param points the points to add to the current score
     */
    public void update(int points) {
        this.currentScore += points;
    }

    /**
     * Gets the current score.
     *
     * @return the current score as an integer
     */
    public int getScore() {
        return this.currentScore;
    }

    /**
     * Resets the score to the default initial value.
     * This is typically called at the start of a new game.
     */
    public void reset() {
        this.currentScore = DEFAULT_SCORE;
    }
}