/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on food consumption.
 */
public class Score {
    // Current score of the player
    private int currentScore;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }
    
    /**
     * Updates the score when the snake consumes food.
     * In a typical snake game, each food item increases the score by a fixed amount.
     */
    public void update() {
        // Increment score by 10 points for each food consumed
        this.currentScore += 10;
    }
    
    /**
     * Gets the current score.
     * 
     * @return the current score
     */
    public int getCurrentScore() {
        return this.currentScore;
    }
    
    /**
     * Resets the score to zero.
     * This would typically be called when starting a new game.
     */
    public void reset() {
        this.currentScore = 0;
    }
}