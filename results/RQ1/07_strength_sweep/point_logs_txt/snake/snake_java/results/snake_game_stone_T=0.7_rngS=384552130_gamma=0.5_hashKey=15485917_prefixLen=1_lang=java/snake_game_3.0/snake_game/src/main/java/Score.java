/**
 * Score class implements the scoring rules for the Snake game.
 * This class handles score tracking and updating logic.
 */
public class Score {
    /** The current score value */
    private int value;
    
    /** The initial score value */
    private static final int INITIAL_SCORE = 0;
    
    /** The points awarded for each food item consumed */
    private static final int POINTS_PER_FOOD = 10;

    /**
     * Constructor for the Score class.
     * Initializes the score to the initial value.
     */
    public Score() {
        this.value = INITIAL_SCORE;
    }

    /**
     * Updates the score when the snake consumes food.
     * Increases the score by the predetermined amount.
     */
    public void update() {
        this.value += POINTS_PER_FOOD;
    }

    /**
     * Resets the score to the initial value.
     */
    public void reset() {
        this.value = INITIAL_SCORE;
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