/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on food consumption.
 */
public class Score {
    // Current score value
    private int value;
    
    // Points awarded for each food item consumed
    private static final int POINTS_PER_FOOD = 10;
    
    /**
     * Default constructor for Score.
     * Initializes the score to zero.
     */
    public Score() {
        this.value = 0;
    }
    
    /**
     * Updates the score when food is consumed.
     * Adds points based on the predefined points per food.
     */
    public void update() {
        this.value += POINTS_PER_FOOD;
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