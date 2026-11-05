/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score updates and provides access to the current score.
 */
public class Score {
    // Current score value
    private int currentScore;
    
    // Default initial score
    private static final int DEFAULT_SCORE = 0;
    
    /**
     * Constructor for Score class.
     * Initializes the score to the default value.
     */
    public Score() {
        this.currentScore = DEFAULT_SCORE;
    }
    
    /**
     * Updates the score when the snake eats food.
     * In this simple implementation, each food item increases the score by 10 points.
     */
    public void update() {
        currentScore += 10;
    }
    
    /**
     * Gets the current score.
     *
     * @return The current score value
     */
    public int getCurrentScore() {
        return currentScore;
    }
    
    /**
     * Resets the score to the default value.
     */
    public void reset() {
        this.currentScore = DEFAULT_SCORE;
    }
}