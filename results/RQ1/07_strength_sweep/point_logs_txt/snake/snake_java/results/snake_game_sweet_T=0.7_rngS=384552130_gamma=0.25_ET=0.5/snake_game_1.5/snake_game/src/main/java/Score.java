/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score updates and reset functionality.
 */
public class Score {
    /** Current score value */
    private int currentScore;
    
    /** Default initial score */
    private static final int DEFAULT_SCORE = 0;
    
    /** Points awarded for eating food */
    private static final int POINTS_PER_FOOD = 10;
    
    /**
     * Default constructor for the Score class.
     * Initializes the score to default value.
     */
    public Score() {
        this.currentScore = DEFAULT_SCORE;
    }
    
    /**
     * Updates the score when food is consumed by the snake.
     * Adds points for each food item eaten.
     */
    public void update() {
        this.currentScore += POINTS_PER_FOOD;
    }
    
    /**
     * Resets the score to initial value.
     */
    public void reset() {
        this.currentScore = DEFAULT_SCORE;
    }
    
    /**
     * Gets the current score.
     * 
     * @return the current score value
     */
    public int getScore() {
        return currentScore;
    }
}