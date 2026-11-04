/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score updates and reset functionality.
 */
public class Score {
    /** The current score value */
    private int currentScore;
    
    /** The initial score value */
    private static final int INITIAL_SCORE = 0;
    
    /** The points awarded for eating food */
    private static final int POINTS_PER_FOOD = 10;
    
    /**
     * Default constructor for the Score class.
     * Initializes the score with the default initial value.
     */
    public Score() {
        this.currentScore = INITIAL_SCORE;
    }
    
    /**
     * Updates the score when the snake eats food.
     * Increases the score by the predefined points per food.
     */
    public void update() {
        this.currentScore += POINTS_PER_FOOD;
    }
    
    /**
     * Resets the score to its initial value.
     */
    public void reset() {
        this.currentScore = INITIAL_SCORE;
    }
    
    /**
     * Gets the current score value.
     *
     * @return the current score
     */
    public int getCurrentScore() {
        return currentScore;
    }
}