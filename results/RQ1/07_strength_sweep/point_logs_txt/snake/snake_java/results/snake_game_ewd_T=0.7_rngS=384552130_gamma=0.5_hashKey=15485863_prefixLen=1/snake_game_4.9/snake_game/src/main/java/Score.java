/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on food consumption.
 */
public class Score {
    // Current score of the player
    private int currentScore;
    
    // Points awarded for each food item consumed
    private static final int POINTS_PER_FOOD = 10;
    
    /**
     * Default constructor for the Score class.
     * Initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }
    
    /**
     * Updates the score when the snake consumes food.
     * Increases the score by the predefined points per food.
     */
    public void update() {
        currentScore += POINTS_PER_FOOD;
    }
    
    /**
     * Gets the current score of the player.
     * 
     * @return the current score
     */
    public int getCurrentScore() {
        return currentScore;
    }
    
    /**
     * Resets the score to zero.
     * Used when starting a new game.
     */
    public void reset() {
        this.currentScore = 0;
    }
}