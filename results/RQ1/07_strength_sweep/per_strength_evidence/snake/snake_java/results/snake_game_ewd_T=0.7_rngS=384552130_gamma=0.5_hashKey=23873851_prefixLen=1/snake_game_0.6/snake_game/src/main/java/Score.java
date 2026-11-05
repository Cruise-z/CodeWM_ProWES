/**
 * Score represents the scoring system in the Snake game.
 * It handles updating and providing access to the current score value.
 */
public class Score {
    private int value;
    private static final int DEFAULT_VALUE = 0;
    
    /**
     * Initializes the score with a default value.
     */
    public Score() {
        this.value = DEFAULT_VALUE;
    }
    
    /**
     * Updates the score by incrementing it by one.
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