/**
 * Score represents the scoring system in the Snake game.
 * It handles the calculation and updating of the player's score.
 */
public class Score {
    // Current score value
    private int value;
    
    /**
     * Constructs a new Score instance with an initial value of 0.
     */
    public Score() {
        this.value = 0;
    }
    
    /**
     * Updates the score when the snake eats food.
     * In a typical snake game, each food item increases the score by a fixed amount.
     */
    public void update() {
        // Increment score by 10 points for each food consumed
        this.value += 10;
    }
    
    /**
     * Gets the current score value.
     *
     * @return the current score
     */
    public int getValue() {
        return value;
    }
    
    /**
     * Resets the score to zero.
     * This is typically called when starting a new game.
     */
    public void reset() {
        this.value = 0;
    }
}