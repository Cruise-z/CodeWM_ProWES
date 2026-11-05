/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score updates and reset functionality.
 */
public class Score {
    /** The current score value */
    private int value;
    
    /** Default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** Points awarded for eating food */
    private static final int POINTS_PER_FOOD = 10;
    
    /**
     * Default constructor for the Score class.
     * Initializes the score with default value.
     */
    public Score() {
        this.value = DEFAULT_SCORE;
    }
    
    /**
     * Updates the score when food is consumed.
     * Adds points for each food item eaten.
     */
    public void update() {
        this.value += POINTS_PER_FOOD;
    }
    
    /**
     * Resets the score to initial value.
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