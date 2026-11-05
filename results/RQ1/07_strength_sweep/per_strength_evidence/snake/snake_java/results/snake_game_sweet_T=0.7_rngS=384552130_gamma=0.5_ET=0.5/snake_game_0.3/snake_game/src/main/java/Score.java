/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score updates and reset functionality.
 */
public class Score {
    /** The current score value */
    private int score;
    
    /** The initial score value */
    private static final int INITIAL_SCORE = 0;
    
    /** The points awarded for each food consumed */
    private static final int POINTS_PER_FOOD = 10;
    
    /**
     * Default constructor for Score class.
     * Initializes the score with default value.
     */
    public Score() {
        this.score = INITIAL_SCORE;
    }
    
    /**
     * Updates the score when the snake consumes food.
     * Increases the score by predefined points per food.
     */
    public void update() {
        score += POINTS_PER_FOOD;
    }
    
    /**
     * Resets the score to its initial value.
     */
    public void reset() {
        score = INITIAL_SCORE;
    }
    
    /**
     * Gets the current score.
     *
     * @return The current score value
     */
    public int getScore() {
        return score;
    }
}