/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score updates and provides access to the current score.
 */
public class Score {
    /** The current score value */
    private int value;
    
    /** The default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** The points awarded for eating food */
    private static final int POINTS_PER_FOOD = 10;

    /**
     * Default constructor initializes the score to zero.
     */
    public Score() {
        this.value = DEFAULT_SCORE;
    }

    /**
     * Updates the score when the snake eats food.
     * Adds points for each food consumed.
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