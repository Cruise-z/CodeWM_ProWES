/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score updates when the snake consumes food.
 */
public class Score {
    // Current score value
    private int value;
    
    /**
     * Constructor initializes the score to zero.
     */
    public Score() {
        this.value = 0;
    }
    
    /**
     * Updates the score when the snake consumes food.
     * In this simple implementation, each food item increases the score by 10 points.
     */
    public void update() {
        this.value += 10;
    }
    
    /**
     * Gets the current score value.
     * 
     * @return The current score
     */
    public int getValue() {
        return this.value;
    }
}