/**
 * Score represents the player's current score in the Snake game.
 * It handles updating and retrieving the score value.
 */
public class Score {
    private int value;
    
    /**
     * Constructs a new Score with an initial value of 0.
     */
    public Score() {
        this.value = 0;
    }
    
    /**
     * Updates the score by incrementing it by 1.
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