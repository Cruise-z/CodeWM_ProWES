/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score updates and resetting.
 */
public class Score {
    // Current score value
    private int currentScore;
    
    // Default initial score
    private static final int INITIAL_SCORE = 0;
    
    /**
     * Constructor for Score class.
     * Initializes the score to zero.
     */
    public Score() {
        this.currentScore = INITIAL_SCORE;
    }
    
    /**
     * Updates the score when the snake eats food.
     * In a simple implementation, each food item increases the score by 10 points.
     */
    public void update() {
        this.currentScore += 10;
    }
    
    /**
     * Resets the score to the initial value.
     */
    public void reset() {
        this.currentScore = INITIAL_SCORE;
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