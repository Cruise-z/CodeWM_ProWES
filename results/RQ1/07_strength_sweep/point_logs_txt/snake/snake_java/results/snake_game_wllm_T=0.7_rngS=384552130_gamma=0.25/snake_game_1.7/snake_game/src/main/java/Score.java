/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on food consumption.
 */
public class Score {
    /** Current score value */
    private int value;
    
    /** Default constructor for Score class */
    public Score() {
        this.value = 0;
    }
    
    /**
     * Updates the score when the snake eats food.
     * Increments the score by 1 point.
     */
    public void update() {
        value++;
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score value
     */
    public int getValue() {
        return value;
    }
}