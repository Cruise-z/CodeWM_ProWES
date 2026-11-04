/**
 * Score represents the scoring system in the Snake game.
 * It handles updating and maintaining the current score.
 */
public class Score {
    // Current score value
    private int currentScore;
    
    /**
     * Constructs a new Score instance with an initial score of zero.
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