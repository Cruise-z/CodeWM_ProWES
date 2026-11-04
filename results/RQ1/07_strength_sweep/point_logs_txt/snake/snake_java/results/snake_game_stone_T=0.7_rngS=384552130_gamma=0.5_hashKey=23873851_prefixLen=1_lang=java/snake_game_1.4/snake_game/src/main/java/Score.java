/**
 * Score class implements the scoring rules for the Snake game.
 * It handles score updates and provides access to the current score.
 */
public class Score {
    // Current score value
    private int points;
    
    /**
     * Constructor initializes the score to zero.
     */
    public Score() {
        this.points = 0;
    }
    
    /**
     * Updates the score when the snake consumes food.
     * In a typical snake game, each food item increases the score by a fixed amount.
     */
    public void update() {
        points += 10; // Increment score by 10 points for each food consumed
    }
    
    /**
     * Gets the current score.
     *
     * @return The current score as an integer
     */
    public int getPoints() {
        return points;
    }
}