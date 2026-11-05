/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score updates and provides the current score value.
 */
public class Score {
    // Current score value
    private int currentScore;
    
    /**
     * Constructor for Score class.
     * Initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }
    
    /**
     * Updates the score when the snake eats food.
     * In a typical snake game, each food item increases the score by a fixed amount.
     */
    public void update() {
        // Increment score by 10 points for each food consumed
        this.currentScore += 10;
    }
    
    /**
     * Gets the current score.
     *
     * @return Current score value
     */
    public int getCurrentScore() {
        return this.currentScore;
    }
}