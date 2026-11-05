/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on food consumption.
 */
public class Score {
    /** The current score of the player */
    private int currentScore;
    
    /** Default constructor for the Score class */
    public Score() {
        // Initialize score to zero
        this.currentScore = 0;
    }
    
    /**
     * Updates the score when the snake eats food.
     * This method increases the score by a fixed amount.
     */
    public void update() {
        // Increment score by 10 points for each food consumed
        this.currentScore += 10;
    }
    
    /**
     * Gets the current score.
     * 
     * @return The current score as an integer
     */
    public int getCurrentScore() {
        return currentScore;
    }
    
    /**
     * Resets the score to zero.
     * This method is typically called when starting a new game.
     */
    public void reset() {
        this.currentScore = 0;
    }
}