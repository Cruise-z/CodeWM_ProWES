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
     * Updates the score when food is consumed.
     * In this implementation, each food consumption increases the score by 10 points.
     */
    public void update() {
        this.value += 10;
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