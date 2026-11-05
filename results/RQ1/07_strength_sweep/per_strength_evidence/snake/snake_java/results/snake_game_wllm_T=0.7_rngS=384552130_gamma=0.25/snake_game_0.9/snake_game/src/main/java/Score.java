/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score updates and provides access to the current score.
 */
public class Score {
    // Current score value
    private int currentScore;
    
    /**
     * Constructor initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }
    
    /**
     * Updates the score when the snake eats food.
     * Currently increments the score by 1 point.
     */
    public void update() {
        currentScore++;
    }
    
    /**
     * Gets the current score.
     *
     * @return The current score value
     */
    public int getCurrentScore() {
        return currentScore;
    }
}