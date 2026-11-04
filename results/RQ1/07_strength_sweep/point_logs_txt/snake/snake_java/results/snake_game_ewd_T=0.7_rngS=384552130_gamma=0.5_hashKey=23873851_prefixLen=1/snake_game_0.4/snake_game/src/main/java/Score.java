/**
 * Score represents the scoring system in the Snake game.
 * It handles updating and maintaining the current score.
 */
public class Score {
    // Current score value
    private int value;
    
    /**
     * Constructs a new Score instance with an initial value of zero.
     */
    public Score() {
        this.value = 0;
    }
    
    /**
     * Updates the score by incrementing it by one.
     * This method is called when the snake successfully consumes food.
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