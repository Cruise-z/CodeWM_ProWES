/**
 * Score class implements the scoring rules for the Snake game.
 * It handles updating the score when food is consumed.
 */
public class Score {
    /** The current score value */
    private int value;
    
    /** The default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** The points awarded for each food item consumed */
    private static final int POINTS_PER_FOOD = 10;

    /**
     * Default constructor for the Score class.
     * Initializes the score to the default value.
     */
    public Score() {
        this.value = DEFAULT_SCORE;
    }
    
    /**
     * Updates the score when food is consumed.
     * Adds points for the food item to the current score.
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