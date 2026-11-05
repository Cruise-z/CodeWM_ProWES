/**
 * Score represents the scoring system in the game.
 * It handles updating the score when food is consumed and retrieving the current score.
 */
public class Score {
    // Current score value
    private int score;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public Score() {
        this.score = 0;
    }
    
    /**
     * Updates the score by incrementing it by one.
     * This method is typically called when the snake consumes food.
     */
    public void update() {
        this.score++;
    }
    
    /**
     * Gets the current score.
     *
     * @return The current score value
     */
    public int getScore() {
        return this.score;
    }
}