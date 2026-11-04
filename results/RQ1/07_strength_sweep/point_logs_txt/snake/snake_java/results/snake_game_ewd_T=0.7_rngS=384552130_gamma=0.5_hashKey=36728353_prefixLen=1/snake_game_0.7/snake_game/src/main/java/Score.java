/**
 * Score represents the scoring system in the Snake game.
 * It handles the calculation and updating of the player's score.
 */
public class Score {
    // Current score value
    private int value;
    
    // Default initial score
    private static final int DEFAULT_SCORE = 0;
    
    // Points awarded for each food consumed
    private static final int POINTS_PER_FOOD = 10;

    /**
     * Initializes the score with a default value.
     */
    public Score() {
        this.value = DEFAULT_SCORE;
    }

    /**
     * Updates the score when the snake consumes food.
     * Increases the score by the predefined points per food.
     */
    public void update() {
        this.value += POINTS_PER_FOOD;
    }

    /**
     * Gets the current score value.
     *
     * @return The current score
     */
    public int getValue() {
        return this.value;
    }
}