/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score updates when the snake consumes food.
 */
public class Score {
    // Current score value
    private int currentScore;
    
    // Default points awarded for eating food
    private static final int POINTS_PER_FOOD = 10;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }
    
    /**
     * Updates the score when the snake eats food.
     * Adds points to the current score.
     */
    public void update() {
        this.currentScore += POINTS_PER_FOOD;
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score value
     */
    public int getCurrentScore() {
        return currentScore;
    }
}