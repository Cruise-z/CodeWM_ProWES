/**
 * Score class implements the scoring rules for the Snake game.
 * This class handles updating and managing the player's score.
 */
public class Score {
    /** The current score of the game */
    private int currentScore;
    
    /** The point value awarded for eating food */
    private static final int POINTS_PER_FOOD = 10;
    
    /**
     * Default constructor for the Score class.
     * Initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }
    
    /**
     * Updates the score when the snake eats food.
     * This method increases the score by the predefined points per food.
     */
    public void update() {
        currentScore += POINTS_PER_FOOD;
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getCurrentScore() {
        return currentScore;
    }
    
    /**
     * Resets the score to zero.
     */
    public void reset() {
        currentScore = 0;
    }
}