/**
 * Score manages the scoring system in the Snake game.
 * It handles updating and tracking the player's score.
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
     * Updates the score when the snake consumes food.
     * Increments the score by one point.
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