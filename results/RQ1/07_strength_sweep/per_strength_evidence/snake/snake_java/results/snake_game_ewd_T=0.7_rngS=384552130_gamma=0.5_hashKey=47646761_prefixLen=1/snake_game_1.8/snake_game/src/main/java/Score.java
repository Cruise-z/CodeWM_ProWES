/**
 * Score represents the scoring system in the Snake game.
 * It handles updating and tracking the player's score.
 */
public class Score {
    // Current score of the player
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
     * @return Current score value
     */
    public int getScore() {
        return score;
    }
}