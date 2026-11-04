/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on food consumption.
 */
public class Score {
    // Current score value
    private int value;
    
    // Default initial score
    private static final int DEFAULT_SCORE = 0;

    /**
     * Default constructor initializes the score to zero.
     */
    public Score() {
        this.value = DEFAULT_SCORE;
    }

    /**
     * Updates the score when the snake consumes food.
     * Increments the score by one point.
     */
    public void update() {
        this.value++;
    }

    /**
     * Gets the current score.
     *
     * @return Current score value
     */
    public int getValue() {
        return value;
    }
}