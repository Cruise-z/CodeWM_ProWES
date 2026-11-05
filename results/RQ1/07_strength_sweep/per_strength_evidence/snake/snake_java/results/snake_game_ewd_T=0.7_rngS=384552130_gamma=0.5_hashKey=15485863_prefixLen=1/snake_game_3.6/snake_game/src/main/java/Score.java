/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score updates and provides access to the current score.
 */
public class Score {
    // Current score value
    private int value;
    
    /**
     * Default constructor for the Score class.
     * Initializes the score to zero.
     */
    public Score() {
        this.value = 0;
    }
    
    /**
     * Updates the score by incrementing it by one.
     * This method is called when the snake successfully eats food.
     */
    public void update() {
        this.value += 1;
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