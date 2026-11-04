/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on food consumption.
 */
public class Score {
    // Current score of the player
    private int points;
    
    /**
     * Default constructor for the Score class.
     * Initializes the score to zero.
     */
    public Score() {
        this.points = 0;
    }
    
    /**
     * Updates the score when the snake eats food.
     * Increments the score by one point.
     */
    public void update() {
        points++;
    }
    
    /**
     * Gets the current score.
     * 
     * @return the current score as an integer
     */
    public int getPoints() {
        return points;
    }
}