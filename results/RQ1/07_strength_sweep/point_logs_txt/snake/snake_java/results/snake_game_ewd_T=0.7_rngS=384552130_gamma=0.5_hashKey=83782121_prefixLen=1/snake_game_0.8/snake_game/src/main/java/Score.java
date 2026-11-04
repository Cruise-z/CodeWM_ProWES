/**
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on food consumption.
 */
public class Score {
    // Current score value
    private int points;
    
    // Default initial score
    private static final int INITIAL_SCORE = 0;
    
    /**
     * Constructor initializes the score to zero.
     */
    public Score() {
        this.points = INITIAL_SCORE;
    }
    
    /**
     * Updates the score when food is consumed by the snake.
     * Increments the score by one point.
     */
    public void update() {
        this.points++;
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score value
     */
    public int getPoints() {
        return this.points;
    }
}