/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on food consumption.
 */
public class Score {
    // Current score of the player
    private int points;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public Score() {
        this.points = 0;
    }
    
    /**
     * Updates the score when the snake consumes food.
     * Increments the score by one point.
     */
    public void update() {
        this.points++;
    }
    
    /**
     * Gets the current score.
     * 
     * @return Current score of the player
     */
    public int getPoints() {
        return this.points;
    }
}