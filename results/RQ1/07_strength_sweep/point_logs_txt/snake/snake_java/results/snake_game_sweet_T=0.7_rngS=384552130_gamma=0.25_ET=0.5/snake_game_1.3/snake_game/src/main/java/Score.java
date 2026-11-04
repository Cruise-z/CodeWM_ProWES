/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score updates and reset functionality.
 */
public class Score {
    /** The current score value */
    private int score;
    
    /** Default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** Points awarded for each food consumed */
    private static final int POINTS_PER_FOOD = 10;
    
    /**
     * Default constructor for the Score class.
     * Initializes the score to the default value.
     */
    public Score() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Updates the score when the snake consumes food.
     * Increases the score by the predefined points per food.
     */
    public void update() {
        this.score += POINTS_PER_FOOD;
    }
    
    /**
     * Resets the score to the default initial value.
     */
    public void reset() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Gets the current score value.
     *
     * @return the current score
     */
    public int getScore() {
        return score;
    }
}