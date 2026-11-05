/**
 * Score represents the scoring system in the Snake game.
 * It handles updating and maintaining the current score.
 */
public class Score {
    // Current score of the game
    private int currentScore;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }
    
    /**
     * Updates the score when the snake consumes food.
     * In a typical implementation, this might increase by a fixed amount.
     */
    public void update() {
        this.currentScore += 10; // Increase score by 10 points for each food consumed
    }
    
    /**
     * Gets the current score.
     *
     * @return The current score
     */
    public int getCurrentScore() {
        return currentScore;
    }
    
    /**
     * Resets the score to zero.
     */
    public void reset() {
        this.currentScore = 0;
    }
}