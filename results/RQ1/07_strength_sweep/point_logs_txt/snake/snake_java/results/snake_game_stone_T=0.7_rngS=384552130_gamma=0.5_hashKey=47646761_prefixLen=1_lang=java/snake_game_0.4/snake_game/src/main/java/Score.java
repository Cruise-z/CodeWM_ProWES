/**
 * Score class implements the scoring rules for the Snake game.
 * It handles updating and managing the player's score.
 */
public class Score {
    // Current score value
    private int currentScore;
    
    /**
     * Constructor initializes the score to zero.
     */
    public Score() {
        this.currentScore = 0;
    }
    
    /**
     * Updates the score when the snake consumes food.
     * In this simple implementation, each food item increases the score by 10 points.
     */
    public void update() {
        this.currentScore += 10;
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score value
     */
    public int getCurrentScore() {
        return currentScore;
    }
}