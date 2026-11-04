/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score updates and reset functionality.
 */
public class Score {
    // Current score value
    private int currentScore;
    
    // Default initial score
    private static final int DEFAULT_SCORE = 0;
    
    /**
     * Constructor initializes the score to the default value.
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
     * Resets the score to the default initial value.
     */
    public void reset() {
        currentScore = DEFAULT_SCORE;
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