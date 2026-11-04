/**
 * Score represents the scoring system in the Snake game.
 * It handles the calculation and updating of the player's score.
 */
public class Score {
    // Current score value
    private int value;
    
    // Default initial score
    private static final int DEFAULT_SCORE = 0;
    
    /**
     * Initializes a new score with the default value.
     */
    public Score() {
        this.value = DEFAULT_SCORE;
    }
    
    /**
     * Updates the score when the snake eats food.
     * In this simple implementation, each food item increases the score by 1.
     */
    public void update() {
        this.value++;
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