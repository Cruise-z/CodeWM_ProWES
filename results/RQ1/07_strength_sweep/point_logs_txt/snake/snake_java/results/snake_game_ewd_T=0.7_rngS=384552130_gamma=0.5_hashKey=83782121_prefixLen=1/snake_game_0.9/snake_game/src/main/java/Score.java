/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on food consumption.
 */
public class Score {
    // Current score value
    private int value;
    
    // Default initial score
    private static final int DEFAULT_SCORE = 0;
    
    // Points awarded for each food consumed
    private static final int POINTS_PER_FOOD = 10;

    /**
     * Constructor initializes the score with a default value.
     */
    public Score() {
        this.value = DEFAULT_SCORE;
    }

    /**
     * Updates the score when the snake consumes food.
     * Adds points to the current score.
     */
    public void update() {
        this.value += POINTS_PER_FOOD;
    }

    /**
     * Gets the current score value.
     *
     * @return the current score
     */
    public int getValue() {
        return this.value;
    }
}