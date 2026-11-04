/**
 * Score represents the scoring system in the game.
 * It handles updating and maintaining the current score.
 */
public class Score {
    // Current score value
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
        currentScore++;
    }
    
    /**
     * Gets the current score.
     *
     * @return The current score value
     */
    public int getCurrentScore() {
        return currentScore;
    }
}