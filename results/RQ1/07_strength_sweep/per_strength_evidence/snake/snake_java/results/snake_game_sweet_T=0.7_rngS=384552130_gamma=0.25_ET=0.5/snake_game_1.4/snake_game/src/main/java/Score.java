/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score updates and reset functionality.
 */
public class Score {
    /** The current score value */
    private int value;
    
    /** The default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** The points awarded for eating food */
    private static final int POINTS_PER_FOOD = 10;
    
    /**
     * Default constructor for the Score class.
     * Initializes the score to the default value.
     */
    public Score() {
        this.value = DEFAULT_SCORE;
    }
    
    /**
     * Updates the score when the snake eats food.
     * Increases the score by the predefined points per food.
     */
    public void update() {
        this.value += POINTS_PER_FOOD;
    }
    
    /**
     * Resets the score to the default initial value.
     */
    public void reset() {
        this.value = DEFAULT_SCORE;
    }
    
    /**
     * Gets the current score value.
     * 
     * @return the current score
     */
    public int getValue() {
        return value;
    }
}