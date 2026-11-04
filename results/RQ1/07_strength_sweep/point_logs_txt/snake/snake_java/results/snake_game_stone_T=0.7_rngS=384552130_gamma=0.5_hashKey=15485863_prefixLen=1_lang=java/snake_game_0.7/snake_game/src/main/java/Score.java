/**
 * Score class implements the scoring rules for the Snake game.
 * It handles updating and tracking the player's score.
 */
public class Score {
    // Current score value
    private int points;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public Score() {
        this.points = 0;
    }
    
    /**
     * Updates the score when the snake consumes food.
     * In this implementation, each food item increases the score by 10 points.
     */
    public void update() {
        points += 10;
    }
    
    /**
     * Gets the current score.
     *
     * @return The current score value
     */
    public int getPoints() {
        return points;
    }
}