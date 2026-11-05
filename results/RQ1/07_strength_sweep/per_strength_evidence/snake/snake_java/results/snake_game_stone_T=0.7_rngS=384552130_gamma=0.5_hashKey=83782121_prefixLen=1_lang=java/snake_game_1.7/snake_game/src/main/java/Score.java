/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on food consumption.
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
     * Increments the score by one point.
     */
    public void update() {
        this.value += 1;
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score value
     */
    public int getValue() {
        return this.value;
    }
}