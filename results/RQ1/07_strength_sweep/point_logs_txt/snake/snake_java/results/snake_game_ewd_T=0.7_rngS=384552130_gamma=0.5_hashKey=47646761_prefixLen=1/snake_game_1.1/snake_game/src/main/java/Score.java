/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on food consumption.
 */
public class Score {
    // Current score value
    private int value;
    
    /**
     * Constructor for the Score class.
     * Initializes the score to zero.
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
     * @return Current score
     */
    public int getValue() {
        return value;
    }
    
    /**
     * Resets the score to zero.
     */
    public void reset() {
        this.value = 0;
    }
}