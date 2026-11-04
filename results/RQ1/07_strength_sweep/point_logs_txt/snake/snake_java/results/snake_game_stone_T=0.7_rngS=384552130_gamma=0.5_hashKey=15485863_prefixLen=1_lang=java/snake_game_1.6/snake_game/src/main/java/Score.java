/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on food consumption.
 */
public class Score {
    // Current score of the player
    private int currentScore;
    
    // Default initial score
    private static final int DEFAULT_SCORE = 0;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public Score() {
        this.currentScore = DEFAULT_SCORE;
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
     * @return Current score value
     */
    public int getCurrentScore() {
        return currentScore;
    }
}