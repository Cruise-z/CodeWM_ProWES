/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on food consumption.
 */
public class Score {
    /** The current score of the player */
    private int currentScore;
    
    /** The base points awarded for each food item consumed */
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
     * Adds the predefined points for each food item to the current score.
     */
    public void update() {
        this.currentScore += POINTS_PER_FOOD;
    }
    
    /**
     * Resets the score to zero.
     * Called when starting a new game.
     */
    public void reset() {
        this.currentScore = 0;
    }
    
    /**
     * Gets the current score.
     *
     * @return The current score as an integer
     */
    public int getCurrentScore() {
        return this.currentScore;
    }
}