/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on food consumption.
 */
public class Score {
    // Current score value
    private int score;
    
    /**
     * Constructor initializes the score to zero.
     */
    public Score() {
        this.score = 0;
    }
    
    /**
     * Updates the score when the snake consumes food.
     * Increments the score by a fixed amount (e.g., 10 points).
     */
    public void update() {
        this.score += 10;
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score value
     */
    public int getValue() {
        return this.score;
    }
}