/**
 * Score class implements the scoring rules for the Snake game.
 * It handles the updating and tracking of the player's score.
 */
public class Score {
    // Current score of the player
    private int currentScore;
    
    // Points awarded for eating food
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
     * Adds points to the current score.
     */
    public void update() {
        this.currentScore += POINTS_PER_FOOD;
    }
    
    /**
     * Gets the current score.
     * 
     * @return the current score
     */
    public int getCurrentScore() {
        return this.currentScore;
    }
}