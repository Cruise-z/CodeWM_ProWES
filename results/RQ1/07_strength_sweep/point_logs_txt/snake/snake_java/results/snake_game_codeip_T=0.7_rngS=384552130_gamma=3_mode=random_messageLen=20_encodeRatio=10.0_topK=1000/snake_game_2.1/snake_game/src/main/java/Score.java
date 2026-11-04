/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score updates and provides access to the current score.
 */
public class Score {
    // Current score value
    private int currentScore;
    
    /**
     * Default constructor for Score class.
     * Initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }
    
    /**
     * Updates the score when the snake eats food.
     * In this simple implementation, each food item increases the score by 10 points.
     */
    public void update() {
        this.currentScore += 10;
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score value
     */
    public int getScore() {
        return this.currentScore;
    }
}