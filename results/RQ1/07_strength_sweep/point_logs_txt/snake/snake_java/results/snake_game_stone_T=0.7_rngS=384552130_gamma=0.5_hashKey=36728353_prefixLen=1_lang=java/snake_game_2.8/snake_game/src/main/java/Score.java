/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on food consumption.
 */
public class Score {
    /** The current score value */
    private int value;
    
    /** The initial score value */
    private static final int INITIAL_VALUE = 0;
    
    /** The points awarded for each food item consumed */
    private static final int POINTS_PER_FOOD = 10;
    
    /**
     * Default constructor for the Score class.
     * Initializes the score to its default value.
     */
    public Score() {
        this.value = INITIAL_VALUE;
    }
    
    /**
     * Updates the score when the snake consumes food.
     * Increases the score by the predefined points per food.
     */
    public void update() {
        this.value += POINTS_PER_FOOD;
    }
    
    /**
     * Resets the score to its initial value.
     */
    public void reset() {
        this.value = INITIAL_VALUE;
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