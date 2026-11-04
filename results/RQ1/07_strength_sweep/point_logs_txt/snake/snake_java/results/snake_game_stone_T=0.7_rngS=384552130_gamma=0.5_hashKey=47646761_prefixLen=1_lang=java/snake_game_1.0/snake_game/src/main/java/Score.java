/**
 * Score class implements the scoring rules for the Snake game.
 * It handles updating and tracking the player's score.
 */
public class Score {
    // Current score value
    private int value;
    
    /**
     * Constructor for the Score class.
     * Initializes the score to zero.
     */
    public Score() {
        this.value = 0;
    }
    
    /**
     * Updates the score when the snake eats food.
     * In this simple implementation, each food item increases the score by 1.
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
        return value;
    }
}