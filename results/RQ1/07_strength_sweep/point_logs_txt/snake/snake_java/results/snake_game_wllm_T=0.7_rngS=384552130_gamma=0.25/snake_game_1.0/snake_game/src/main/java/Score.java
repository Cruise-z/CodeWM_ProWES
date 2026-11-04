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
     * Updates the score when the snake eats food.
     * Increments the score by one point.
     */
    public void update() {
        this.value++;
    }
    
    /**
     * Gets the current score.
     *
     * @return The current score value
     */
    public int getValue() {
        return this.value;
    }
}