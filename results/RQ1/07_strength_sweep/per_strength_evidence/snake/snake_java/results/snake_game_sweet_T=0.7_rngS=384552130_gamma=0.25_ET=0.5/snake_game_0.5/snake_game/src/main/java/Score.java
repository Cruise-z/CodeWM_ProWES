/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on food consumption.
 */
public class Score {
    // Current score value
    private int value;
    
    // Default initial score
    private static final int INITIAL_SCORE = 0;
    
    /**
     * Constructor initializes the score to the default initial value.
     */
    public Score() {
        this.value = INITIAL_SCORE;
    }
    
    /**
     * Updates the score when the snake consumes food.
     * In this implementation, each food item increases the score by 10 points.
     */
    public void update() {
        this.value += 10;
    }
    
    /**
     * Gets the current score value.
     *
     * @return The current score
     */
    public int getValue() {
        return this.value;
    }
}