/**
 * Score class implements the scoring rules for the Snake game.
 * It handles updating the score when the snake consumes food.
 */
public class Score {
    // Current score value
    private int value;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public Score() {
        this.value = 0;
    }
    
    /**
     * Updates the score by incrementing it by one point.
     */
    public void update() {
        this.value++;
    }
    
    /**
     * Gets the current score value.
     * 
     * @return the current score
     */
    public int getValue() {
        return this.value;
    }
}