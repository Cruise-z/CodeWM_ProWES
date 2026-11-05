/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score during gameplay.
 */
public class Score {
    /** The current score of the player */
    private int currentScore;
    
    /** Points awarded for eating food */
    private static final int POINTS_PER_FOOD = 10;
    
    /**
     * Constructor initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }
    
    /**
     * Updates the score when the snake eats food.
     * Adds points per food to the current score.
     */
    public void update() {
        this.currentScore += POINTS_PER_FOOD;
    }
    
    /**
     * Resets the score to zero.
     * Called at the start of a new game.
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