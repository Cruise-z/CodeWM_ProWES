/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on food consumption.
 */
public class Score {
    /** The current score of the player */
    private int currentScore;
    
    /** The points awarded for each food item consumed */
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
     * Adds points based on the predefined points per food.
     */
    public void update() {
        this.currentScore += POINTS_PER_FOOD;
    }
    
    /**
     * Gets the current score of the player.
     *
     * @return The current score as an integer
     */
    public int getCurrentScore() {
        return this.currentScore;
    }
    
    /**
     * Resets the score to zero.
     */
    public void reset() {
        this.currentScore = 0;
    }
}