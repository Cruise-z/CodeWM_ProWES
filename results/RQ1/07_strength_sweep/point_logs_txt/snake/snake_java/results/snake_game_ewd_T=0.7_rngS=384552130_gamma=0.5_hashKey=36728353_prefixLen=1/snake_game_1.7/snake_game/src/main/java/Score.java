/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on food consumption.
 */
public class Score {
    /** The current score value */
    private int value;
    
    /** The default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** The points awarded for each food item consumed */
    private static final int POINTS_PER_FOOD = 10;
    
    /**
     * Constructor initializes the score to the default value
     */
    public Score() {
        this.value = DEFAULT_SCORE;
    }
    
    /**
     * Updates the score when the snake consumes food
     */
    public void update() {
        this.value += POINTS_PER_FOOD;
    }
    
    /**
     * Resets the score to the default value
     */
    public void reset() {
        this.value = DEFAULT_SCORE;
    }
    
    /**
     * Gets the current score value
     * 
     * @return The current score
     */
    public int getValue() {
        return this.value;
    }
}