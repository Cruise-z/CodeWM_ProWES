/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score updates and provides access to the current score.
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
     * In this simple implementation, each food item increases the score by 1.
     */
    public void update() {
        value++;
    }
    
    /**
     * Gets the current score.
     *
     * @return The current score value
     */
    public int getValue() {
        return value;
    }
}