/**
 * Score represents the scoring system in the game.
 * It handles updating and providing the current score.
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
     * In this simple implementation, the score increases by 10 points.
     */
    public void update() {
        this.currentScore += 10;
    }
    
    /**
     * Gets the current score.
     *
     * @return The current score value
     */
    public int getCurrentScore() {
        return this.currentScore;
    }
}