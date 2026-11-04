/**
 * Score represents the scoring system in the Snake game.
 * It handles updating and providing access to the current score value.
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
     * Updates the score by incrementing it by one.
     */
    public void update() {
        value++;
    }
    
    /**
     * Gets the current score value.
     *
     * @return the current score
     */
    public int getValue() {
        return value;
    }
}